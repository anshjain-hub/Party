// Validate required fields
if (!partyId) { ec.message.addError("partyId is required"); return }
if (!firstName) { ec.message.addError("firstName is required"); return }
if (!lastName) { ec.message.addError("lastName is required"); return }

// Check Party exists
def party = ec.entity.find("mantle.party.Party").condition("partyId", partyId).one()
if (!party) { ec.message.addError("Party not found for partyId: ${partyId}"); return }

// Create Person
def person = ec.entity.makeValue("mantle.party.Person")
person.partyId = partyId
person.firstName = firstName
person.lastName = lastName
if (dateOfBirth) person.dateOfBirth = dateOfBirth
person.create()

// Return response
responseMessage = "Person ${firstName} ${lastName} created successfully!"
