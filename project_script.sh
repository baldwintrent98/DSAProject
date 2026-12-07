makepdf() { more "$@"  | enscript -Ejava -b`whoami` -i4 -2rG -o - | ps2pdf - `whoami`Submission.pdf;}
astyle --mode=java *.java
javac *.java

java Driver <~hristescu/public_html/classes/dsa/shop_input1.txt >ProjectSampleruns.txt 2>>ProjectSampleruns.txt
java Driver <~hristescu/public_html/classes/dsa/shop_input2.txt >>ProjectSampleruns.txt 2>>ProjectSampleruns.txt
java Driver <~hristescu/public_html/classes/dsa/shop_input3.txt >>ProjectSampleruns.txt 2>>ProjectSampleruns.txt

more ProjectStatus.txt ProjectConclusions.txt project_script.sh Driver.java  >>allfiles.txt
# uncomment and update the line below to incorporate all supporting classes you have developed
more CNode.java>>allfiles.txt
more Customer.java>>allfiles.txt
more DEQ.java>>allfiles.txt
more Driver.java>>allfiles.txt
more ExtendedQueueException.java>>allfiles.txt
more ExtendedQueueInterface.java>>allfiles.txt
more Item.java>>allfiles.txt
more ListA.java>>allfiles.txt
more ListCDLS.java>>allfiles.txt
more ListException.java>>allfiles.txt
more ListIndexOutOfBoundsException.java>>allfiles.txt
more ListInterface.java>>allfiles.txt
more ListRA.java>>allfiles.txt
more Node.java>>allfiles.txt
more QueueException.java>>allfiles.txt
more QueueInterface.java>>allfiles.txt
more QueueSLS.java>>allfiles.txt
more StackException.java>>allfiles.txt
more StackInterface.java>>allfiles.txt
more Stack.java>>allfiles.txt
more Store.java>>allfiles.txt

# more SuppClass1.java SuppClass2.java >>allfiles.txt
more ProjectSampleruns.txt >>allfiles.txt
makepdf allfiles.txt