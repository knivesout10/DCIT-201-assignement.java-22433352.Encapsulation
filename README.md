Explain why the class has no setBalance():

A balance should only change if an action has been taken place: withdraw(), transfer(), deposit().
A setBalance() method would let any code skip pin check, transactions limits, and the balance check.


Explain why there is no getPin():

The pin is a secret. Outside code never needs to read it.It only needs to check the wallet that the user typed. 
The class does the comparision itself inside withdraw() and changePin() . 
A getPin method would let any code read the pin and then use it to take money from the wallet 


What could go wrong if Balance were public 
Any code with access to wallet could: 
1- Create money from nothing 
2- Have an impossible negative balance 
3- Wipe a user's walllet without a pin  

