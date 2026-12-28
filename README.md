# dcit201-assignment1-java-22476020

Q1
-why there is no set balance
introducing a setbalance() method will let the code skip all the checks; the amount, the daily limit, the PIN , and they count the transaction as well. it will allow anyone to just set any number.

-why there is no getPin()
the pin is a secret. if the code can read it, anyone can steal the pin and withdraw.

-if the balance were public, any code can set the wallet balance to any number and skip any checks

Q2
Vehicle
|_________ Trotro
|_________ Taxi
|_________ IntercityBus
|_________VIPBus

i added this method to the teaxi class
@Override
public String getRegistrationNumber(){
return "TAXI-123"
}
the is the compilation error i got
"Cannot override the final method from the Vehicle"
this error ocurred because getRegistrationNumber() is declared as final in the vehicle class.
a final method cannot be overriden bya subclass.

Q3
Compile-time polymorphismis shown through method overloading. in this, the bonus method is overloaded because there aretwo methods with the same name but different parameters.
-bonus()
-bonus(double percent)

Run time polymorphism is shown through method overriding. the Employee class declares methods for example calculatePay(). Each subclass provides its own version of these methods.java decides which version of the method to run while the program executes.

Q4
i tried t0 create an object directly from the Notification class using code similar to this:
Notification notification = new notification("0234567889", "hello");
it gave me a compiler error.

this occured vecause Notification is an abstract classs. An abstract class cannot be usedto create objects directly. it's supposed to serve as a parent class for more specific classes.

Notification is an abstract class because all notification typesshare common properties and behaviour. they may all have a recipient and message for example. an abstract class can contain feilds, constructors, concrete methods, and abstract methods.
the relationship is an "is-a" relationship. and emailnotification is a notification, same for smsnotification, and push notification

schedulable is an interface becasue schedulingis an ability, not an object.
