import java.io.*;
import  java.util.*;
class UserMainCode{
public int evenDigitsum(int input1){
 int n=Math.abs(input1);
        
            int sum=0;
            while(n>0){
                if((n%10)%2==0){
                sum=sum+n%10;}
                n=n/10;
                
            } 
            n=sum;
        
         return (int) n;
}}