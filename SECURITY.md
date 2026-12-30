# Security

This repository is early-stage software, not a supported production release. Do not put credentials, payment keys, personal data or production endpoints with secrets in source or logs. Environment files, signing keys and built APKs belong outside version control.

For security-sensitive reports, use GitHub's private vulnerability reporting **if enabled**. Otherwise avoid posting exploit details or personal data publicly; ask the maintainer to establish a private channel via the repository's issue tracker. No response-time or security-audit SLA is promised.

The native app does not require the legacy FastAPI/MongoDB service. The latter is a development scaffold with permissive CORS; do not expose it directly on the public internet without access controls and configuration review.
