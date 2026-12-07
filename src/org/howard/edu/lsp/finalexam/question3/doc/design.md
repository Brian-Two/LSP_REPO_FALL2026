# Part B · CRC cards

**Class:** Reservation

**Responsibilities:** Hold a fixed facility, requester, and duration for one booking. Expose these through read-only accessors.

**Collaborators:** Facility, Requester

**Class:** Facility

**Responsibilities:** Associate the facility name with its hourly rate. The initial facility catalog assigns 50 to classrooms, 100 to conference rooms, and 250 to auditoriums. Reject unsupported facility types when resolving a facility.

**Collaborators:** None

**Class:** Requester

**Responsibilities:** Keep the name, email, and pricing category together. Expose an operation that applies the category multiplier to a base cost.

**Collaborators:** RequesterCategory

**Class:** RequesterCategory

**Responsibilities:** Represent the student, faculty, and standard multipliers as 0.50, 0.75, and 1.00. Map other requester types to standard, matching the original default.

**Collaborators:** None

**Class:** ReservationPricer

**Responsibilities:** Compute hourly rate times hours, then ask the requester to apply the category multiplier. Return the resulting total.

**Collaborators:** Reservation, Facility, Requester

**Class:** ReservationService

**Responsibilities:** Coordinate processing. Compute the price once, show the confirmation, append the record, request notification, then report the processing time using an injected clock. If saving raises an I/O error, report it and continue as the original does.

**Collaborators:** Reservation, ReservationPricer, ConfirmationOutput, ReservationRepository, ConfirmationNotifier, Clock

**Class:** ConfirmationOutput

**Responsibilities:** Define operations for showing reservation details and total, reporting a storage error, and displaying the processing timestamp.

**Collaborators:** Reservation

**Class:** ConsoleConfirmationOutput

**Responsibilities:** Print the original confirmation heading and labeled requester, facility, hours, and total lines. Report storage exceptions with their stack traces and print the final processing timestamp.

**Collaborators:** ConfirmationOutput, Reservation

**Class:** ReservationRepository

**Responsibilities:** Define the operation for appending a priced reservation and reporting an I/O failure to the caller.

**Collaborators:** Reservation

**Class:** FileReservationRepository

**Responsibilities:** Append one line to reservations.txt containing requester name, facility name, hours, and total in the original comma-separated order. Close the writer after use.

**Collaborators:** ReservationRepository, Reservation

**Class:** ConfirmationNotifier

**Responsibilities:** Define the operation for notifying a requester at the supplied email address.

**Collaborators:** None

**Class:** ConsoleConfirmationNotifier

**Responsibilities:** Print the original “Sending confirmation to” message with the email address.

**Collaborators:** ConfirmationNotifier
