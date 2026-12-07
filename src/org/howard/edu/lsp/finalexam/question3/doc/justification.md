# Part C · Design justification

For a two-hour student booking in a conference room, the facility supplies 100 per hour. The pricer computes 200, and the requester applies the student multiplier to return 100. The service passes that same total to both the confirmation output and the repository. A discount change belongs to the requester category. A room-rate change belongs to the facility catalog. Neither requires editing file or console code.

The read-only reservation keeps the requester, facility, and hours together throughout processing. Grouping each name with its associated information removes the original need for callers to coordinate six writable fields. The service still controls the order of effects, including the original decision to continue to notification after a file error.

The repository, output, and notifier each expose the operation the service needs. A change to the saved line format is local to FileReservationRepository. A different notification channel can implement ConfirmationNotifier. Pricing can be tested using only domain objects, while a service test can use an in-memory repository, recording output and notifier objects, and a fixed clock to verify the sequence and timestamp.
