Sistemul trebuie să gestioneze locurile dintr-o parcare — înregistrarea mașinilor care intră/ies,
și alocarea unui loc liber


Detaliile?
E o parcare cu mai multe etaje?
Există tipuri de locuri (normal, handicap, electric)?
Trebuie să avem bilet / plată automată?
E un sistem fizic real-time (cu bariere și senzori) sau doar logic?

Ok, deci avem nevoie de un sistem care să:
1️⃣ aloce locuri libere rapid,
2️⃣ gestioneze ieșirea și actualizarea statusului,
3️⃣ suporte mai multe tipuri de vehicule și locuri,
4️⃣ fie extensibil pentru viitoare funcționalități (plată, rezervare).

Design orientat pe obiecte, bazat pe entitățile naturale din problemă:
ParkingLot
├── List<ParkingLevel>
├── TicketManager
└── PaymentProcessor

ParkingLevel
├── List<ParkingSpot>

ParkingSpot
├── id
├── type (COMPACT, LARGE, HANDICAPPED)
├── isAvailable
├── Vehicle currentVehicle

Vehicle
├── licensePlate
├── VehicleType (MOTORCYCLE, CAR, TRUCK)

Ticket
├── entryTime
├── exitTime
├── calculateFee()


Fluxul de intrare:
1️⃣ Vehicle ajunge la intrare
2️⃣ Sistemul caută un loc liber potrivit (în funcție de VehicleType)
3️⃣ Generează un ticket și marchează locul ocupat.”

„Fluxul de ieșire:
1️⃣ Se citește ticketul
2️⃣ Se calculează taxa
3️⃣ Locul se eliberează.

Dacă extindem sistemul la 1000+ locuri, căutarea unui loc liber linear poate fi lentă.
Aș introduce o structură de date precum un PriorityQueue<ParkingSpot> pentru fiecare tip, ca să obțin O(log n) la alocare.”
Dacă devine distribuit (mai multe parcări), am nevoie de un ParkingService cu o bază de date partajată sau cache local.”
Pentru reziliență, putem adăuga un layer de messaging între senzori și sistemul central.