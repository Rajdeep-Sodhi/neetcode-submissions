class Solution {
    /*
    this is a decision tree problem where at every step we decide
    to either use an open Parentheses or close Parentheses 
        every time we use an open Parentheses drecement n

        use a counter for close Parentheses too, if counter is
        0 then we must use open Parentheses
    */
    List<String> result;
    public List<String> generateParenthesis(int n) {
        result = new ArrayList<>();
        helper(n, 0, "");
        return result;

    }
    public void helper(int openLeft, int closeNeeded, String unFinished){
        if(closeNeeded == 0){
            helper(openLeft -= 1, closeNeeded += 1, unFinished += "(");
        }
        else if(openLeft > 0){
            int open = openLeft - 1;
            int close = closeNeeded + 1;
            String current = unFinished + "(";
            helper(open, close, current);
            open = openLeft;
            close = closeNeeded - 1;
            current = unFinished + ")";
            helper(open, close, current);
        }
        else{
            while(closeNeeded > 0){
                unFinished += ")";
                closeNeeded-=1;
            }
            result.add(unFinished);
        }

    }
}
