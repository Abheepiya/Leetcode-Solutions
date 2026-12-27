class Solution {
    public String trafficSignal(int timer) {
        return switch (timer) {
            case 0 -> "Green";
            case 30 -> "Orange";
            case Integer val when val>30 && val<=90 -> "Red";
            default -> "Invalid";
        };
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
