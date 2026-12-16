# ToxGredient Privacy Policy

*Last updated: 2026-12-16*

This policy explains what information ToxGredient ("the app") collects,
why, and how to delete it.

## Who this is from

ToxGredient is developed by Huzaifa Usman. Questions about
this policy or your data can be sent to **toxgredient@gmail.com**.

## What we collect

**Account information.** If you create an account (email/password, Google,
or Apple sign-in), we store your name, email address, and a unique account
ID through Firebase Authentication. If you use "Continue as Guest," no
account is created and nothing in this section applies — your data stays
only on your device.

**Scan history and profile.** For signed-in accounts, your scan history and
health-profile flags (e.g. pregnant, diabetic, hypertensive, allergy-prone —
entirely optional and set by you) are stored in Cloud Firestore so they
follow you to a second device. For guest sessions, this data is stored
only locally on your device and is never sent anywhere.

**Camera / photos.** The barcode scanner and label-photo feature use your
camera. Label photos are processed entirely on-device using Google's ML
Kit text recognition — the image itself is never uploaded or stored
anywhere; only the matched ingredient text is used within the app.

**Push notification token.** If notifications are enabled, your device
registers a Firebase Cloud Messaging token so we can alert you when a
scanned product has a high-concern ingredient. This token is not linked to
any other service.

**Assistant / chat messages.** If you use the in-app assistant, your
typed question (and relevant product/ingredient context) is sent to
Google's Gemini API to generate a reply. This is not linked to your
ToxGredient account identity.

## Third-party services this app talks to

| Service | What's sent | Why |
|---|---|---|
| Firebase Authentication (Google) | Email, password (hashed by Firebase, never stored by us in plain form) | Account sign-in |
| Cloud Firestore (Google) | Profile, scan history, push token | Cross-device sync |
| Google Gemini API | Your typed chat messages | In-app assistant replies |
| Open Food Facts (public API) | Scanned barcode | Looking up product info |
| USDA FoodData Central (public API) | Scanned barcode / product name | Nutrition facts |
| GitHub (public repo, read-only) | Nothing from you | Fetching the reference chemical/product database |

We do not sell your data, and we do not share it with anyone beyond the
services listed above, which process it solely to provide the
functionality described.

## Your choices

- **Guest mode** avoids creating any account or cloud data entirely.
- You can turn off notifications at any time from the Profile tab.
- You can edit your name/email from the Profile tab.

## Deleting your data

**In the app:** Profile tab → Delete account. This immediately and
permanently deletes your account, profile, and synced scan history.

**Without the app:** email **toxgredient@gmail.com** from the address associated
with your account, requesting deletion. We will delete your account and
associated data within 30 days and confirm by email.

Locally-stored data from guest sessions is deleted the moment you
uninstall the app, since it never leaves your device.

## Children's privacy

ToxGredient is not directed at children and does not knowingly collect
data from children under 13 (or the relevant minimum age in your
jurisdiction).

## Changes to this policy

If this policy changes, the "Last updated" date above will change
accordingly. Material changes affecting how your data is used will be
noted in the app's update notes.
