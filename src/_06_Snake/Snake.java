package _06_Snake;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

public class Snake {
	public static final Color SNAKE_COLOR = Color.BLUE;
	public static final int BODY_SIZE = 50;

	private SnakeSegment head;
	private ArrayList<SnakeSegment> snake;

	public Direction currentDirection;

	private boolean canMove = true;

	public Snake(Location location) {
		snake = new ArrayList<SnakeSegment>();
		head = new SnakeSegment(location, BODY_SIZE);
		snake.add(head);

		currentDirection = Direction.RIGHT;
	}

	public void feed() {
		//1. add a new SnakeSegment object to the snake
		//i do not know how to make this less complicated sorry
		Location locationOfLastSegment = new Location(snake.getLast().getLocation().x, snake.getLast().getLocation().y);

		if (snake.size()>1) {
			Location locationOfSecondToLast = new Location(snake.get(snake.size() - 2).getLocation().x, snake.get(snake.size() - 2).getLocation().y);

			//add one under
			if (locationOfLastSegment.x == locationOfSecondToLast.x && locationOfLastSegment.y > locationOfSecondToLast.y) {
				snake.add(new SnakeSegment(new Location(locationOfLastSegment.x, locationOfLastSegment.y + 1), BODY_SIZE));
			}

			//add one above
			else if (locationOfLastSegment.x == locationOfSecondToLast.x && locationOfLastSegment.y < locationOfSecondToLast.y) {
				snake.add(new SnakeSegment(new Location(locationOfLastSegment.x, locationOfLastSegment.y - 1), BODY_SIZE));
			}

			//add one to the right
			else if (locationOfLastSegment.x > locationOfSecondToLast.x && locationOfLastSegment.y == locationOfSecondToLast.y) {
				snake.add(new SnakeSegment(new Location(locationOfLastSegment.x + 1, locationOfLastSegment.y), BODY_SIZE));
			}

			//add one to the left
			else {
				snake.add(new SnakeSegment(new Location(locationOfLastSegment.x - 1, locationOfLastSegment.y), BODY_SIZE));
			}
		}

		else  {
			switch (currentDirection) {
				case UP: {
					snake.add(new SnakeSegment(new Location(locationOfLastSegment.x, locationOfLastSegment.y + 1), BODY_SIZE));
					break;
				}
				case DOWN: {
					snake.add(new SnakeSegment(new Location(locationOfLastSegment.x, locationOfLastSegment.y - 1), BODY_SIZE));
					break;
				}
				case LEFT: {
					snake.add(new SnakeSegment(new Location(locationOfLastSegment.x + 1, locationOfLastSegment.y), BODY_SIZE));
					break;
				}
				case RIGHT: {
					snake.add(new SnakeSegment(new Location(locationOfLastSegment.x - 1, locationOfLastSegment.y), BODY_SIZE));
					break;
				}
			}
		}
	}

	public Location getHeadLocation() {
		//2. return the location of the snake's head
		return head.getLocation();
	}

	public void update() {
		//1. use a switch statement to check on the currentDirection
		//   of the snake and calculate its next x and y position.
		Location snakeHeadPrevLocation = head.getLocation();

		//updates head only
		switch (currentDirection) {
			case UP:{
				head.setLocation(new Location(head.getLocation().x, head.getLocation().y-1));
				canMove = true;
				break;
			}
			case DOWN:{
				head.setLocation(new Location(head.getLocation().x, head.getLocation().y+1));
				canMove = true;
				break;
			}
			case LEFT:{
				head.setLocation(new Location(head.getLocation().x-1, head.getLocation().y));
				canMove = true;
				break;
			}
			case RIGHT:{
				head.setLocation(new Location(head.getLocation().x+1, head.getLocation().y));
				canMove = true;
				break;
			}
		}
		//2. Iterate through the SnakeSegments in reverse order
		//2a. Update each snake segment to the location of the segment 
		//    in front of it.

		//updates body
		for (int i=snake.size()-1; i>0; i--) {
			if (i==1){
				//3. set the location of the head to the new location calculated in step 1
				snake.get(i).setLocation(snakeHeadPrevLocation);
				//4. set canMove to true
				canMove = true;
			}
			//moves the last segment of the snake to the segment before's location
			else {
				snake.get(i).setLocation(snake.get(i - 1).getLocation());
				canMove = true;
			}
		}
	}

	public void setDirection(Direction d) {
		//1. set the current direction equal to the passed in Direction only if canMove is true.
		//   set canMove equal to false.
		//   make sure the snake cannot completely reverse directions.
		if (canMove) {
			currentDirection = d;
			canMove = false;
		}
	}

	public void reset(Location loc) {
		//1. clear the snake
		snake.clear();
		//2. set the location of the head
		head.setLocation(loc);
		//3. add the head to the snake
		snake.add(head);
	}

	public boolean isOutOfBounds() {
		//1. complete the method so it returns true if the head of the snake is outside of the window
		//   and false otherwise
		if (head.getLocation().x<0 || head.getLocation().y<0 || head.getLocation().x==15 || head.getLocation().y==12) {
			return true;
		}
		return false;
	}
	
	public boolean isHeadCollidingWithBody() {
		//1. complete the method so it returns true if the head is located
		//   in the same location as any other body segment
		for (int i=1; i<snake.size(); i++) {
			if (i == snake.indexOf(head)){
				break;
			}
			else if (head.getLocation().x == snake.get(i).getLocation().x && snake.get(i).getLocation().y == head.getLocation().y) {
				return true;
			}
		}
		return false;
	}

	public boolean isLocationOnSnake(Location loc) {
		//1. complete the method so it returns true if the passed in
		//   location is located on the snake
		for (SnakeSegment snakeSegment : snake) {
			if (snakeSegment.getLocation().equals(loc)) {
				return true;
			}
		}
		return false;
	}

	public void draw(Graphics g) {
		for (SnakeSegment s : snake) {
			s.draw(g);
		}
	}
}
