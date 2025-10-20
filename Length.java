class Length{
    public static void main(String[] args) {
        maxlengthofstring();
    }
    public static void maxlengthofstring(){
        String[] s = {"CDAC","IET","Sunbeam","IACSD","KNOWIT ","Infoway"};
        int max_length = s[0].length();
        for (int i = 1; i < s.length; i++) {
            if(s[i].length() > max_length){
                max_length = s[i].length();
            }

            
        }
        System.out.println("the length of largest string in array is "+max_length);
    }
}
