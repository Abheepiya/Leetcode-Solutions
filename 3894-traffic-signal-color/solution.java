class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0)
            return "Green";
        else if (timer == 30)
            return "Orange";
        else if (timer>30 && timer<=90)
            return "Red";
        else
            return "Invalid";
        // return switch (timer) {
        //     case 0 -> "Green";
        //     case 30 -> "Orange";
        //     case Integer val when val>30 && val<=90 -> "Red";
        //     default -> "Invalid";
        // };
    }
}
/*
older version java
  switch (timer) {
           case 0:
                return "Green";
                break;
            case 30:
                return "Orange";
                break;
            case 30<x<=90: not supported
                return "Red";
                break;
            default:
                return "Invalid";
        }
*/
