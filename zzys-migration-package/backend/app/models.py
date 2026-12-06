"""Platform + business models now all live in models_gen (generated from
the migrated openGauss schema). This shim keeps existing imports working."""
from .models_gen import (Base, Department, LoginLog, User,  # noqa: F401
                         UserPermission)
