# Project card

## Team anti-UPS

Team name:

| Name         | GitHub username |
| ------------ | --------------- |
| Marina Shqau | Salemtec        |
| Ernest Elezi | ErnestElezi     |

Repository: https://github.com/Salemtecg/Postal_office_system-OOP-project.git

## The idea

What the program does, in two sentences:
The program is  a platform that handles parcel deliveries for a postal office.
The system allows management of drivers, parcels and clients for a successful delivery.

Who uses it, and what they want to get done:
Post office employees and managers.

## Classes

Four to eight classes. Leave out the console class and main.

| Class         | What it is responsible for, in one sentence              |
| ------------- | -------------------------------------------------------- |
| PostOffice    | Adds and handles client list                             |
| Wearehouse    | Adds parcels and delegates them to the divers            |
| BankAccount   | Handles withdrawals and deposits                         |
| Parcel        | Holds data for a parcel and evaluates the shipping price |
| SpecialParcel | Inherits from parcel and adds extra fees                 |
| Letter        | Inherits from parcel with a fixed size and weight        |
| Size          | Holds the size used for the parcel                       |
| Address       | Holds the general address                                |
| Person        | Interface that holds data for the person                 |
| Driver        | Inherits from person and delivers parcels                |
| Client        | Inherits form person and hold the delivered parcels      |

## Relationships

- Hierarchy: abstract class Person with sub-classes Driver and Client.
  The method each subclass does differently: special parcels and letters override the evaluate method.
	- Owns a list: PostOffice holds a list of Clients and is the only class that changes it.
- Enum: SpecialType with the constants Hasardous, Fragile, Luxury, FoodItem, each carrying a fee multipyer.

## Menu

At least four actions:
1. List all Packages( Filters )
 2. Add Client  
 3. Add Package
 4. Add Driver
 5. Delegate Package ( assign to  driver)
 6. Ship Package ( mark as completed )
 7. List Clients
 8. Refund
 9. View Stats  
10. Quit

## Sprint 2

What the finished program will do that this version will not, in one sentence:

## Who builds what first

| Member | The part they build first |
|--------|---------------------------|
|        |                           |
