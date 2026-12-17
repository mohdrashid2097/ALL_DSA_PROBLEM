package allJavaNewFeatues;

public sealed class SealedA permits SealedB,SealedC {
	
	public void getMessage() {
		System.out.println("Sealed Classes Example");
	}

}
