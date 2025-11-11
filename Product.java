

/**
 * @author hp
 * @version 1.0
 * @created 11-Nov-2025 10:48:07 AM
 */
public class Product {

	protected String id;
	public String name;
	public User m_User;
	public ShopingCart m_ShopingCart;
	public Payment m_Payment;

	public Product(){

	}

	public void finalize() throws Throwable {

	}

	public String getId(){
		return "";
	}

	public String getName(){
		return "";
	}

	/**
	 * 
	 * @param h
	 */
	protected void setId(String h){

	}

	/**
	 * 
	 * @param k
	 */
	public void setName(String k){

	}

}