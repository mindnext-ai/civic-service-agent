"""Sensitive-field masking for non-admin responses (PII protection)."""

ID_KEYS = {"idCard", "idNumber", "id_card", "id_number", "shenFenZheng"}
PHONE_KEYS = {"phone"}


def _mask_id(v: str) -> str:
    if len(v) >= 10:
        return v[:6] + "*" * (len(v) - 10) + v[-4:]
    if len(v) >= 4:
        return v[:2] + "*" * (len(v) - 2)
    return "*" * len(v)


def _mask_phone(v: str) -> str:
    if len(v) >= 7:
        return v[:3] + "****" + v[-4:]
    return "*" * len(v)


def mask_dict(d: dict) -> dict:
    """Mask id-card / phone values in-place; returns the same dict."""
    if not isinstance(d, dict):
        return d
    for k, v in list(d.items()):
        if not isinstance(v, str) or not v:
            continue
        kl = k.lower()
        if "idcard" in kl or "idnumber" in kl or kl in ("id_card", "id_number",
                                                        "shenfenzheng"):
            d[k] = _mask_id(v)
        elif "phone" in kl:
            d[k] = _mask_phone(v)
    return d
