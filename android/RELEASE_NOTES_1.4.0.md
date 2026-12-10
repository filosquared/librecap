# LibreCap Android 1.4.0

A large update to the native Android app: new look, many new features, and smoother performance.
Android only; nothing outside `android/` changed.

## New

- **Background notifications** for new grades, messages, remarks, announcements, homework/tests and
  attendance changes (WorkManager, per-category switches, optional quiet hours 22:00–07:00).
  Lock-screen notifications hide the content.
- **Calendar** screen with upcoming tests and homework grouped by month, with filters and a
  "past events" toggle.
- **Messages:** reply, forward, search, and real attachment download with Open and Share.
- **Grades:** detail screen, weighted average, grade type (final, semester, predicted, behaviour),
  colour-coded grade badges.
- **Attendance:** percentage ring, excused/unexcused counts, absences per subject, monthly records,
  semester filter.
- **Remarks** screen, **homework "done" marks** and **reminders** the evening before a deadline.
- **Home-screen widget** with today's remaining lessons and the lucky number.
- **Settings** rebuilt: theme (system/light/dark + pure black AMOLED), five accent colours,
  animation level (full/reduced/off), sync interval, background-check interval, quiet hours,
  clear downloaded attachments, version and update check.
- Polish error messages; maintenance breaks reported clearly.

## Changed

- New design (tonal dark theme, rounded cards, new navigation bar) with entrance, press, count-up
  and screen-transition animations that follow the animation setting.
- Each screen remembers its scroll position when you open a detail and come back.
- Sub-screens (Homework, Calendar, Remarks, Attendance, Settings) have a back arrow and return to
  the tab they were opened from.
- Release builds are now shrunk and optimised (R8) and strip debug logging.

## Fixed

- Attendance: excused absences ("Nieobecność uspr.") were counted as unexcused.
- Attendance and Calendar filter rows no longer overflow.
- Update link is only followed when it points to `https://github.com/`.

## Build

```bash
cd android
./gradlew :app:assembleRelease      # shrunk; signed when android/keystore.properties exists
./gradlew :app:assembleFast         # optimised build signed with the debug key, for testing only
```

The `fast` and `debug` builds install as `com.filiplopes.librecap.dev` next to the release app.
Never distribute them. Release signing uses your own keystore via the git-ignored `android/keystore.properties` (see README).
