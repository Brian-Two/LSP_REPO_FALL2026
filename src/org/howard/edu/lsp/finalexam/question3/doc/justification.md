# Part C · Design justification

For a two-hour student booking in a conference room, ReservationService gives FacilityCatalog the room name and the type CONFERENCE_ROOM. The catalog returns a Facility carrying the $100 hourly rate. ReservationPricer multiplies that rate by two hours, then asks the requester to apply the student multiplier of 0.50 to the $200 base cost. The service uses the resulting $100 for both the confirmation and the saved record. If the catalog receives an unsupported type, it raises the original exception before the service displays or saves a confirmation.

The original processReservation() interprets both facility and requester type codes. In this design, a conference-room rate change requires one edit to the rate table in FacilityCatalog. A student discount change belongs to RequesterCategory. ReservationPricer uses the facility and requester supplied by the reservation, so its calculation applies to every supported combination.

The read-only reservation keeps the requester, facility, and hours together throughout processing. Grouping each name with its associated information removes the original need for callers to coordinate six writable fields. The service still controls the order of effects, including the original decision to continue to notification after a file error.

The repository, output, and notifier each expose the operation the service needs. A change to the saved line format is local to FileReservationRepository. A different notification channel can implement ConfirmationNotifier. Pricing can be tested using only domain objects, while a service test can use an in-memory repository, recording output and notifier objects, and a fixed clock to verify the sequence and timestamp.
