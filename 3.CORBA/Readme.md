====================================================================
   CORBA CALCULATOR (CLIENT–SERVER)
   Distributed Computing Systems – Practical
   Using Java 8 (CORBA-supported JDK)
====================================================================

─────────────────────────────────────────────
1️⃣  INTRODUCTION
─────────────────────────────────────────────
This experiment demonstrates a CORBA-based calculator 
using Java 8 (which includes CORBA packages). 

Components:
• Calc.idl          — IDL definition file
• CalcServer.java   — Server implementation
• CalcClient.java   — Client program
• WssCalculator/    — Auto-generated CORBA stubs & skeletons


====================================================================
SETUP AND EXECUTION ON macOS
====================================================================

─────────────────────────────────────────────
STEP 1 — Set up Java 8 (Amazon Corretto)
─────────────────────────────────────────────
Install manually or use Homebrew:
    brew install --cask corretto8

Set environment variables:
    export JAVA_HOME=/Users/<username>/Library/Java/JavaVirtualMachines/corretto-1.8.0_472/Contents/Home
    export PATH=$JAVA_HOME/bin:$PATH

Verify installation:
    java -version

Expected output:
    openjdk version "1.8.0_472"
    OpenJDK Runtime Environment Corretto-8.472.08.1
    OpenJDK 64-Bit Server VM Corretto-8.472.08.1


─────────────────────────────────────────────
STEP 2 — Compile the IDL File
─────────────────────────────────────────────
    idlj -fall Calc.idl

Generated folder:
    WssCalculator/
        Calc.java
        CalcHelper.java
        CalcHolder.java
        _CalcStub.java
        CalcPOA.java


─────────────────────────────────────────────
STEP 3 — Compile All Java Files
─────────────────────────────────────────────
    javac WssCalculator/*.java CalcServer.java CalcClient.java


─────────────────────────────────────────────
STEP 4 — Start CORBA Name Service
─────────────────────────────────────────────
    tnameserv -ORBInitialPort 1050

Expected output:
    Initial Naming Context: ...
    Ready.


─────────────────────────────────────────────
STEP 5 — Start the Server
─────────────────────────────────────────────
    java CalcServer -ORBInitialPort 1050 -ORBInitialHost localhost

Expected output:
    CalcServer ready and waiting ...


─────────────────────────────────────────────
STEP 6 — Start the Client
─────────────────────────────────────────────
    java CalcClient -ORBInitialPort 1050 -ORBInitialHost localhost

Example Run:
----------------------------------------------------------
==========================================
   CORBA Calculator Application
==========================================

Enter operation in format: <operator> <num1> <num2>
Operators:
   1 = ADD
   2 = SUB
   3 = MUL
   4 = DIV

Enter your input: 1 4 5
Result of the operation: 9

Do you want to continue? (1 = Yes / 0 = No): 0

>> Shutting down server...
>> Client terminated successfully.
==========================================
----------------------------------------------------------


─────────────────────────────────────────────
STEP 7 — Verification
─────────────────────────────────────────────
✅ CORBA Name Service (tnameserv) started  
✅ Server registered object reference  
✅ Client successfully invoked remote method  
✅ Output verified


─────────────────────────────────────────────
NOTES (macOS)
─────────────────────────────────────────────
• Each of tnameserv, server, and client should run 
  in separate terminal windows.
• Port 1050 is the default for the CORBA Name Service.
• Java 8 is mandatory — newer Java versions removed CORBA.


====================================================================
SETUP AND EXECUTION ON WINDOWS
====================================================================

─────────────────────────────────────────────
STEP 1 — Install Java 8
─────────────────────────────────────────────
Download Amazon Corretto 8 or Oracle JDK 8:
👉 https://aws.amazon.com/corretto/
👉 https://www.oracle.com/java/technologies/javase/javase-jdk8-downloads.html

Install it, then set environment variables:

Open Command Prompt (as Administrator) and run:
    setx JAVA_HOME "C:\Program Files\Amazon Corretto\jdk1.8.0_472"
    setx PATH "%JAVA_HOME%\bin;%PATH%"

Restart Command Prompt and check:
    java -version

Expected:
    openjdk version "1.8.0_472"


─────────────────────────────────────────────
STEP 2 — Compile the IDL File
─────────────────────────────────────────────
Navigate to your project folder:
    cd C:\Users\<YourName>\Desktop\CORBA

Run:
    idlj -fall Calc.idl

This generates the WssCalculator folder with Java bindings.


─────────────────────────────────────────────
STEP 3 — Compile Java Files
─────────────────────────────────────────────
    javac WssCalculator\*.java CalcServer.java CalcClient.java


─────────────────────────────────────────────
STEP 4 — Start the CORBA Name Service
─────────────────────────────────────────────
Open a new Command Prompt and run:
    tnameserv -ORBInitialPort 1050

Expected output:
    Initial Naming Context: ...
    Ready.


─────────────────────────────────────────────
STEP 5 — Run the Server
─────────────────────────────────────────────
Open another Command Prompt and run:
    java CalcServer -ORBInitialPort 1050 -ORBInitialHost localhost

Expected:
    CalcServer ready and waiting ...


─────────────────────────────────────────────
STEP 6 — Run the Client
─────────────────────────────────────────────
In a third Command Prompt window, run:
    java CalcClient -ORBInitialPort 1050 -ORBInitialHost localhost

Sample Execution:
----------------------------------------------------------
==========================================
   CORBA Calculator Application
==========================================

Enter your input: 3 7 8
Result of the operation: 56

Do you want to continue? (1 = Yes / 0 = No): 0

>> Shutting down server...
>> Client terminated successfully.
==========================================
----------------------------------------------------------


─────────────────────────────────────────────
NOTES (Windows)
─────────────────────────────────────────────
• Make sure `idlj` and `tnameserv` are in your PATH 
  (both come with JDK 8).
• If `tnameserv` fails to start, ensure no other process 
  is using port 1050.
• Each component (NameService, Server, Client) 
  should run in a separate CMD window.


====================================================================
FINAL RESULT
====================================================================
✅ Successfully implemented CORBA-based Calculator  
✅ Verified on macOS (ARM/Intel) and Windows 10/11  
✅ Demonstrated remote method invocation via ORB  
✅ Correct output for all arithmetic operations  
✅ Safe shutdown through client invocation

====================================================================
END OF DOCUMENT
====================================================================
