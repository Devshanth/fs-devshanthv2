# Database design

Entities: Club, Event, Venue, Registration and Category.

- Club 1 — many Event.
- Venue 1 — many Event.
- Event 1 — many Registration.
- Event many — many Category.

The applications use separate H2 in-memory databases. Data resets when the respective application stops.
