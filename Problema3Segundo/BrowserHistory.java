package Problema3Segundo;
import java.util.Stack;

public class BrowserHistory {
    private Stack <String> prevStack;
    private Stack <String> nextStack;
    String current;

    public BrowserHistory(String p) {
        this.prevStack = new Stack<>();
        this.nextStack = new Stack<>();
        this.current = p;
    }

    public void visit(String q){
        prevStack.push(current);
        current = q;
        nextStack.clear();
        System.out.println("Visited : " + q);
    }

    public void back(){
        if(prevStack.isEmpty()){
            System.out.println("No history on stack: ");
        }else{
            nextStack.push(current);
            current = prevStack.pop();
            System.out.println("Back to : " + current);
        }
    }

    public void forward(){
        if(nextStack.isEmpty()){
            System.out.println("No forward pages to visit: ");
        }else{
            prevStack.push(current);
            current = nextStack.pop();
            System.out.println("Forward to : " + current);
        }
    }

}
