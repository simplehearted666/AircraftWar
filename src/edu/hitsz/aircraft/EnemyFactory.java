package edu.hitsz.aircraft;

public interface EnemyFactory {
    public abstract AbstractAircraft createEnemy(int Hp, int Speed);
}
