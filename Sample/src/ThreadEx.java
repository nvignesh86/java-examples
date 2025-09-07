class Data{
	int a;
	Data(int a){
		this.a = a;
	}
	
	public synchronized void incrementData() {
	  this.a++;
	  System.out.println("Data->"+this.a);
	}
}

class ThreadProcess extends Thread{
	Data data;
	ThreadProcess(Data data){
		this.data = data;		
	}
	
	public void run() {
		this.data.incrementData();
	}
}


public class ThreadEx{	
	public static void main(String args[]) {
		Data data = new Data(5);
		ThreadProcess t = new ThreadProcess(data);
		t.start();
		ThreadProcess t1 = new ThreadProcess(data);
		t1.start();
		ThreadProcess t2 = new ThreadProcess(data);
		t2.start();
		ThreadProcess t3 = new ThreadProcess(data);
		t3.start();
	}
}


