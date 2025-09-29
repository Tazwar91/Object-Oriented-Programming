
class output_trace { 

static{System.out.println("static block 2 called ");} 

 

output_trace() { System.out.println("Constructor called"); } 

 

static{System.out.println("static block 1 called ");} 

 

output_trace(int b) {  

print_j(); 

System.out.println("Constructor called"); } 

 

{System.out.println("Block is called");} 

 

 

public void static_count(){ 

System.out.println("Total Static blocks: 2");} 

 

public void print_j() 

{System.out.print("Total Static blocks: 3");} 

 

public static void main(String args[]) 

{ 

System.out.println("Welcome to Java Class"); 

output_trace t1 = new output_trace(); 

output_trace t2 = new output_trace(6); 

t1.static_count(); 

} 

} 

