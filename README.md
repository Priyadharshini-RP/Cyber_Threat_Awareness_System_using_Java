# Cyber_Threat_Awareness_System_using_Java

This program is a simple Cyber Threat Awareness System developed using Java. It is used to identify basic cyber threats and provide safety suggestions to the user.

The program starts by taking the user’s name as input and creating a User object. Then it allows the user to enter details of two cyber threats, including the threat type and message.

Each threat is represented using a Threat class, which stores:

Threat type
Threat message
A method to display details

The User class stores all threats in an array and provides methods to:

Add threats
Display all threats

An Analyzer class is used to check each threat and give suggestions based on its type:

If the threat is Weak Password, it suggests using a strong password
If it is Phishing, it warns not to click unknown links
Otherwise, it gives a general safety message

After displaying all threats, the system analyzes them and prints appropriate suggestions. Finally, it shows that the system is safe.
