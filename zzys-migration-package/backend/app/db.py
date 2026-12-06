from sqlalchemy import create_engine
from sqlalchemy.dialects import registry
from sqlalchemy.orm import sessionmaker

from . import gauss_dialect  # noqa: F401  (side effect: makes module importable)
from .config import DATABASE_URL

registry.register("opengauss.psycopg2", "app.gauss_dialect", "OpenGaussDialect")

engine = create_engine(DATABASE_URL, pool_pre_ping=True, pool_size=5,
                       max_overflow=5)
SessionLocal = sessionmaker(bind=engine, autoflush=False, expire_on_commit=False)


from sqlalchemy import event  # noqa: E402


@event.listens_for(SessionLocal, "before_flush")
def _drop_none_attrs(session, flush_context, instances):
    """The openGauss dialect path renders INSERTs with every column;
    unset attributes would be sent as explicit NULL and defeat the
    tables' DEFAULT values (e.g. registered_capital DEFAULT 0).
    Remove None-valued attributes from pending objects so the
    database defaults apply, mirroring the original JPA behavior."""
    for obj in list(session.new):
        for col in obj.__table__.columns:
            if obj.__dict__.get(col.key) is None:
                obj.__dict__.pop(col.key, None)


def get_db():
    db = SessionLocal()
    try:
        yield db
    finally:
        db.close()
