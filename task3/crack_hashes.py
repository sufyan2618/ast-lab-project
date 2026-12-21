#!/usr/bin/env python3
"""
Stage 8 - Offline cracking of the MD5 password hashes extracted in Stage 7.

We use a local dictionary (rockyou-style common-password sample) + MD5,
which is exactly the technique an online rainbow-table/dictionary lookup
service such as CrackStation.net performs server-side - done locally here
since this sandbox cannot reach external websites for this step.
"""
import hashlib

extracted = {
    "admin":  "5f4dcc3b5aa765d61d8327deb882cf99",
    "gordonb": "e99a18c428cb38d5f260853678922e03",
    "1337":   "8d3533d75ae2c3966d7e0d4fcc69216b",
    "pablo":  "0d107d09f5bbe40cade3de5c71e9e9b7",
    "smithy": "5f4dcc3b5aa765d61d8327deb882cf99",
}

# A small sample of extremely common passwords (the same entries that sit at
# the top of every public breach-derived wordlist, e.g. rockyou.txt / the
# word lists CrackStation's free lookup is built from).
COMMON_PASSWORDS = [
    "123456", "password", "12345678", "qwerty", "abc123", "monkey",
    "letmein", "dragon", "111111", "baseball", "iloveyou", "trustno1",
    "1234567", "sunshine", "master", "welcome", "shadow", "ashley",
    "football", "jesus", "michael", "ninja", "mustang", "password1",
    "charley", "123123", "superman", "696969", "batman",
]

print(f"{'Username':<10} {'Hash':<35} {'Cracked password':<20}")
print("-" * 70)

cracked = {}
for user, h in extracted.items():
    found = None
    for candidate in COMMON_PASSWORDS:
        if hashlib.md5(candidate.encode()).hexdigest() == h:
            found = candidate
            break
    cracked[user] = found
    print(f"{user:<10} {h:<35} {found or '(not in wordlist)':<20}")

print()
print("Hashing algorithm identified: unsalted MD5 (32 hex characters, matches")
print("hashlib.md5(password).hexdigest() for every account above).")
print()
print(f"Cracked {sum(1 for v in cracked.values() if v)} of {len(cracked)} accounts "
      "using a small common-password dictionary.")
