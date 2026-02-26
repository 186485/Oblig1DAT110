package no.hvl.dat110.messaging;

import no.hvl.dat110.TODO;

public class Message {

	// the up to 127 bytes of data (payload) that a message can hold
	private byte[] data;

	// construction a Message with the data provided
	public Message(byte[] data) {
		//Ferdig prosjekt
		// TODO - START

        if(data == null ){
            throw new IllegalArgumentException("Data kan ikke væære null");
        }
        if(data.length > 127){
            throw new IllegalArgumentException("Over 127");
        }
        this.data = data;

		// TODO - END
	}

	public byte[] getData() {
		return this.data; 
	}

}
