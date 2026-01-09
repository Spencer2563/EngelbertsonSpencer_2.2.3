/*
 * Activity 2.2.2
 * 
 * A Player class the PhraseSolverGame
 */
import java.util.Scanner;

public class Player
{
  /* your code here - attributes */
  private double points;
  private String name;
  private Scanner input;
  /* your code here - constructor(s) */ 
  public Player(){
    System.out.println("Enter player name:");
    input = new Scanner(System.in);
    name = input.nextLine();
    points = 0;
    System.out.println("Hello: " + name);
  }

  public Player(String inputName)
  {
    name = inputName;
    points = 0;
    System.out.println("Hello: " + name);
  }
  /* your code here - accessor(s) */ 
  public double getPoints(){
    return points;
  }
  public String getName(){
    return name;
  }
  /* your code here - mutator(s) */ 
  public void addPoints(int p){
    points += p;
  }
  public void setName(String newName){
    name = newName;
  }

}