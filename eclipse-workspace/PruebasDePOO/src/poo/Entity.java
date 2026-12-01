package poo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Entity {
	private List<Integer> pos;
	private Integer id;
	private String name;

	public List<Integer> setPosition(Integer x, Integer y, Integer z) {
		List<Integer> setPos = new ArrayList<Integer>();
		setPos.add(x);
		setPos.add(y);
		setPos.add(z);

		return this.pos = setPos;
	}

	public List<Integer> getPosition() {
		return pos;
	}

	public Integer getID() {
		return id;
	}

	public String setName(String newName) {
		return this.name = newName;
	}

	public String getName() {
		return name;
	}
}

class Monster extends Entity {
	private Integer life;
	private HashMap<String, Boolean> prop;

	public Integer getLife() {
		return life;
	}

	public Integer setLife(Integer newLife) {
		return this.life = newLife;
	}

	public HashMap<String, Boolean> getProperties() {
		return prop;
	}

	public Boolean getExactProperties(String input) {
		Boolean state = prop.get(input);
		return state;
	}

	class Players extends Entity {
		private Integer life;
		private HashMap<String, Boolean> prop;


		public Integer getLife() {
			return life;
		}

		public Integer setLife(Integer newLife) {
			return this.life = newLife;
		}

		public HashMap<String, Boolean> getProperties() {
			return prop;
		}

		public Boolean getExactProperties(String input) {
			Boolean state = prop.get(input);
			return state;
		}
		
	}
}
