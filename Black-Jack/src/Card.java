public class Card {
    String type;
    String value;

    Card(String value, String type){
        this.value = value;
        this.type = type;
    }

    public int getValue(){
        if("AJQK".contains(value)){
            if(isAce()){
                return 11;
            }
            return 10;
        }
        return Integer.parseInt(value);
    }

    public boolean isAce() {
        return value.equals("A");
    }

    public String getImagePath(){
        return "cards/" + toString() + ".png";
    }

    public String toString(){
        return value + "-" + type;
    }

}