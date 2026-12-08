# Part B · CRC cards

**Class:** Reservation

**Responsibilities:** Hold a fixed facility, requester, and duration for one booking. Expose these through read-only accessors.

**Collaborators:** Facility, Requester

**Class:** Facility

**Responsibilities:** Keep the facility name and its quoted hourly rate together for this booking. Supply the name for confirmation and storage and the rate for pricing.

**Collaborators:** None

**Class:** FacilityCatalog

**Responsibilities:** Own the hourly rate table: CLASSROOM costs $50, CONFERENCE_ROOM costs $100, and AUDITORIUM costs $250. Given a facility name and type, look up the type and return a Facility with that name and rate. For an unknown type, throw IllegalArgumentException with the message "Unsupported facility type".

**Collaborators:** Facility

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

**Responsibilities:** Ask FacilityCatalog to resolve the requested facility by name and type. Create a Reservation using that facility, the requester, and the requested hours. Ask ReservationPricer for the price once, show the confirmation, append the record, request notification, then report the processing time using an injected clock. If saving raises an I/O error, report it and continue as the original does.

**Collaborators:** FacilityCatalog, Reservation, Requester, ReservationPricer, ConfirmationOutput, ReservationRepository, ConfirmationNotifier, Clock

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
