package ejercicios.interfaces;

public interface Intercambiable<T> {
	
	T getA();
    T getB();
    void setA(T a);
    void setB(T b);
	
	default void apply() {
		T aux = getA();
        setA(getB());
        setB(aux);
	}
}
