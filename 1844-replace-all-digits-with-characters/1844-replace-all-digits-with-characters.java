class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        char ch[]=s.toCharArray();
        for(int i=1;i<ch.length;i+=2)
        {
            int d=ch[i]-'0';
            char c=(char)(ch[i-1] + d);
            sb.append(ch[i-1]);
            sb.append(c);
        }
        if(s.length()%2!=0)
        {
            sb.append(ch[ch.length-1]);
        }
        return sb.toString();
    }
}