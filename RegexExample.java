/* an overview of patterns in java
first we import these java packages
*/
import java.util.regex.Pattern;
import java.util.regex.Matcher;
/*Next we make the class where this is going to be applied: e.g Down below*/
public class RegexExample{
public static void main(String []args){
  //Creating a new Pattern object with Pattern.compile as <factory method because Pattern's constructor is private and this is more descriptive>
  Pattern pattern=Pattern.compile("/*d{3}-d{4}");/*The pattern you chose*/ 
  Matcher matcher=pattern.matcher("Call 555-1234");//The matching input to evaluate from-to scan an input or create a matcher
  if(matcher.find()){
    System.out.println("Found: "+matcher.group());
}
}
