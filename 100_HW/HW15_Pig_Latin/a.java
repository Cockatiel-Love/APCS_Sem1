/*
   * Author:
   * Date:
   * Collaborator(s):
*/


import java.util.Scanner;

class a {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence.");
        String sent = sc.nextLine();
        String ans = "";
        while(sent.indexOf(" ")!=-1){
            int space = sent.indexOf(" ");
            String word = sent.substring(0,space);
            //pig translation
            if (word.indexOf("a")!=0&&word.indexOf("e")!=0&&word.indexOf("i")!=0&&word.indexOf("o")!=0&&word.indexOf("u")!=0){
            	if (word.indexOf("a")==1||word.indexOf("e")==1||word.indexOf("i")==1||word.indexOf("o")==1||word.indexOf("u")==1){
            		word = (word.substring(1,word.length())+"-"+word.substring(0,1)+"ay");
            	}
            	else{
            	    word = (word.substring(2,word.length())+"-"+word.substring(0,2)+"ay");
            	}
            }
            else{
            	word = (word+"-way");
            } 
            //update
            sent = sent.substring(space+1);
            ans = ans +" "+ word;
        }
        if (sent.indexOf("a")!=0&&sent.indexOf("e")!=0&&sent.indexOf("i")!=0&&sent.indexOf("o")!=0&&sent.indexOf("u")!=0){
        	if (sent.indexOf("a")==1||sent.indexOf("e")==1||sent.indexOf("i")==1||sent.indexOf("o")==1||sent.indexOf("u")==1){
        		sent = (sent.substring(1,sent.length())+"-"+sent.substring(0,1)+"ay");
        	}
        	else{
        	    sent = (sent.substring(2,sent.length())+"-"+sent.substring(0,2)+"ay");
        	}
        }
        else{
        	sent = (sent+"-way");
        }
        ans = ans + " " + sent;
        System.out.println(ans.substring(1,ans.length()));
	}
}
