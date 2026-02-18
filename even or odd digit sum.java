import java.io.*;
import  java.util.*;
class UserMainCode{
public int EvenOddDigitsSum(int input1,String input2){
int n=Math.abs(input1);
        
            int sum=0;
            if(input2.equals("odd")){
            while(n>0){
                if((n%10)%2!=0){
                sum=sum+n%10;}
                n=n/10;
                
            } 
            n=sum;
        
         return (int) n;}
         else {
             
            while(n>0){
                if((n%10)%2==0){
                sum=sum+n%10;}
                n=n/10;
                
            } 
            n=sum;
        
         return (int) n;
         }
}}