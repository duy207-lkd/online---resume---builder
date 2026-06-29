package Service;

public interface Saveable {
	void save(Object data,String filename) throws Exception;
	Object load(String filename) throws Exception;
}