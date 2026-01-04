# City guilds - Visitor example

In this exercise I will implement various locations/entities/guilds in a city that a traveling Merchant may visit. The Merchant shouldn't contain logic about what it should do at every single different guild, neither should the Guilds contain logic for accepting a Merchant. This behaviour should be contained within a class specifically created for the event of a Merchant and a Guild interacting with each other. The Merchant will do different things depending on what type of Guild it visits exactly.

A quirk in this example that I have not seen widely used in examples I have studied is that my MerchantVisitor class will contain a Merchant field so that it can also be affected by the events of the visit. Whether this is appropriate I leave for debate at this time.

This example was written with Java25, but should work with Java23 and possibly lower versions. The entire program is contained within the default package and no project files are associated.