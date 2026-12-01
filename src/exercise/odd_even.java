package exercise;

public class odd_even {
    public static void main(String[] args) {
        int num[]={23, 30, 45, 17,50};
        String even="";
        String odd="";

        for(int i=0;i<num.length;i++){
            if(num[i]%2==0){
                even+=num[i]+" ";
            }else{
                odd+=num[i]+" ";
            }
        }
        System.out.println("Even Numbers: "+even);
        System.out.println("Odd Numbers: "+odd);
    }
}

                
                
  
