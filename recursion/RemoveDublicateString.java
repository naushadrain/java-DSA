public class RemoveDublicateString{

    public static void removeDublicate(String str, String newStr,int idx, boolean map){
        //base class
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }
        char ch = str.charAt(idx);
        if(newStr.indexOf(ch) == -1 && map == false){
            newStr += ch;
            removeDublicate(str, newStr, idx+1, true);
        }else if(newStr.indexOf(ch) == -1 && map == true){
            removeDublicate(str, newStr, idx+1, false);
        }else{
            removeDublicate(str, newStr, idx+1, map);
        }
        
    }

    public static void main(String[] args){
        String str = "appnaacollege";
        string newStr = "";
        removeDublicate(str, newStr, 0, false);
        System.out.println(newStr);
        // for(int i = 0; i<str.length(); i++){
        //     char ch = str.chartAt(i);
        //     if(newStr.indexOf(ch) == -1){
        //         newStr += ch;
        //     }
        //     System.out.println(newStr);
        // }
    }
}