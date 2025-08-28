package Java_Prototype;

abstract class GameCharacter implements Cloneable {
    protected String name;
    protected int health;
    protected int damage;
    protected int atack_power;

    public GameCharacter(String name, int health, int damage, int atack_power) {
        this.name = name;
        this.health = health;
        this.damage = damage;
        this.atack_power = atack_power;
    }

    public abstract GameCharacter clone();

    @Override
    public String toString(){
        return name + " Health: " + health + " Damage: " + damage + " Atack Power: " + atack_power;
    }
}

class Warrior extends GameCharacter {
    public Warrior(String name, int health, int damage, int atack_power) {
        super(name, health, damage, atack_power);
    }

    @Override
    public GameCharacter clone(){
        return new Warrior(this.name, this.health, this.damage, this.atack_power);
    }

    public void setName(String name) { this.name = name; }
    public void setHealth(int health) { this.health = health; }
    public void setDamage(int damage) { this.damage = damage; }
    public void setAtackPower(int atack_power) { this.atack_power = atack_power; }
}

class Mage extends GameCharacter {
    public Mage(String name, int health, int damage, int atack_power) {
        super(name, health, damage, atack_power);
    }
    @Override
    public GameCharacter clone(){
        return new Mage(this.name, this.health, this.damage, this.atack_power);
    }

    public void setName(String name) { this.name = name; }
    public void setHealth(int health) { this.health = health; }
    public void setDamage(int damage) { this.damage = damage; }
    public void setAtackPower(int atack_power) { this.atack_power = atack_power; }
}

class Archer extends GameCharacter {
    public Archer(String name, int health, int damage, int atack_power) {
        super(name, health, damage, atack_power);
    }
    @Override
    public GameCharacter clone(){
        return new Archer(this.name, this.health, this.damage, this.atack_power);
    }

    public void setName(String name) { this.name = name; }
    public void setHealth(int health) { this.health = health; }
    public void setDamage(int damage) { this.damage = damage; }
    public void setAtackPower(int atack_power) { this.atack_power = atack_power; }
}

class Healer extends GameCharacter {
    public Healer(String name, int health, int damage, int atack_power) {
        super(name, health, damage, atack_power);
    }
    @Override
    public GameCharacter clone(){
        return new Healer(this.name, this.health, this.damage, this.atack_power);
    }

    public void setName(String name) { this.name = name; }
    public void setHealth(int health) { this.health = health; }
    public void setDamage(int damage) { this.damage = damage; }
    public void setAtackPower(int atack_power) { this.atack_power = atack_power; }
}

class Knight extends GameCharacter {
    public Knight(String name, int health, int damage, int atack_power) {
        super(name, health, damage, atack_power);
    }
    @Override
    public GameCharacter clone(){
        return new Knight(this.name, this.health, this.damage, this.atack_power);
    }

    public void setName(String name) { this.name = name; }
    public void setHealth(int health) { this.health = health; }
    public void setDamage(int damage) { this.damage = damage; }
    public void setAtackPower(int atack_power) { this.atack_power = atack_power; }
}

class Paladin extends GameCharacter {
    public Paladin(String name, int health, int damage, int atack_power) {
        super(name, health, damage, atack_power);
    }
    @Override
    public GameCharacter clone(){
        return new Paladin(this.name, this.health, this.damage, this.atack_power);
    }

    public void setName(String name) { this.name = name; }
    public void setHealth(int health) { this.health = health; }
    public void setDamage(int damage) { this.damage = damage; }
    public void setAtackPower(int atack_power) { this.atack_power = atack_power; }
}

public class PrototypeGameCharacter {
    public static void main(String[] args) {
        Warrior warriorProto = new Warrior("Conan", 100, 10, 10);
        Mage mageProto = new Mage("Gandalf", 100, 10, 10);
        Archer archerProto = new Archer("Legolas", 100, 10, 10);
        Healer healerProto = new Healer("Merlin", 100, 10, 10);
        Knight knightProto = new Knight("Aragorn", 100, 10, 10);
        Paladin paladinProto = new Paladin("Gimli", 100, 10, 10);

        Warrior warrior1 = (Warrior) warriorProto.clone();
        warrior1.setName("Conan the Barbarian");
        warrior1.setHealth(100);
        warrior1.setDamage(10);
        warrior1.setAtackPower(10);
        System.out.println(warrior1.toString());

        Mage mage1 = (Mage) mageProto.clone();
        mage1.setName("Gandalf the White");
        mage1.setHealth(100);
        mage1.setDamage(10);
        mage1.setAtackPower(10);
        System.out.println(mage1.toString());

        Archer archer1 = (Archer) archerProto.clone();
        archer1.setName("Legolas");
        archer1.setHealth(100);
        archer1.setDamage(10);
        archer1.setAtackPower(10);
        System.out.println(archer1.toString());

        Healer healer1 = (Healer) healerProto.clone();
        healer1.setName("Merlin");
        healer1.setHealth(100);
        healer1.setDamage(10);
        healer1.setAtackPower(10);
        System.out.println(healer1.toString());

        Knight knight1 = (Knight) knightProto.clone();
        knight1.setName("Aragorn");
        knight1.setHealth(100);
        knight1.setDamage(10);
        knight1.setAtackPower(10);
        System.out.println(knight1.toString());

        Paladin paladin1 = (Paladin) paladinProto.clone();
        paladin1.setName("Gimli");
        paladin1.setHealth(100);
        paladin1.setDamage(10);
        paladin1.setAtackPower(10);
        System.out.println(paladin1.toString());
    }
}
