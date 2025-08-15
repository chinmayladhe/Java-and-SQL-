// Problem Statement – Vohra went to a movie with his friends in a Wave theatre and during  break time he bought pizzas, puffs and cool drinks. Consider   the following prices : 

import java.util.*;

class Main{
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no of pizzas bought:");
        int pizzas=sc.nextInt();
        System.out.println("Eter the no of puffs bought");
        int puffs=sc.nextInt();
        System.out.println("Enter the no of cold drink bought");
        int colddrink=sc.nextInt();

        int total=pizzas*100+puffs*20+colddrink*10;
        System.out.println("Bill Details");
        System.out.println("No of pizzas:"+pizzas);
        System.out.println("No of puffs:"+puffs);
        System.out.println("No of cold drink:"+colddrink);
        System.out.println("Total price="+total);
        System.out.println("ENJOY THE SHOW");

    }
}