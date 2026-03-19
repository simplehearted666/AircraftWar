package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;

public interface PropFactory {
    public abstract BaseProp createProp(AbstractAircraft enemy);
}
