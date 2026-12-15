import java.util.*;

public class PacketSwitchingSim {
    static class Packet {
        private final int seqNo;
        private final String payload;
        private final boolean moreFragments;

        public Packet(int seqNo, String payload, boolean moreFragments) {
            this.seqNo = seqNo;
            this.payload = payload;
            this.moreFragments = moreFragments;
        }

        public int getSeqNo() { return seqNo; }
        public String getPayload() { return payload; }

        @Override
        public String toString() {
            return "Packet[seqNo=" + seqNo + ", payload=" + payload + ", moreFragments=" + moreFragments + "]";
        }
    }

    public void simulate(String message, int mtu) {
        List<Packet> networkQueue = fragmentMessage(message, mtu);

        Collections.shuffle(networkQueue);
        System.out.println("Packets arriving at destination (Out-of-Order):");
        for (Packet p : networkQueue) {
            System.out.println(p);
        }

        String reassembled = reassemblePackets(networkQueue);
        System.out.println("\nReassembled Message: " + reassembled);
    }

    private List<Packet> fragmentMessage(String message, int mtu) {
        List<Packet> packets = new ArrayList<>();
        int seq = 0;
        for (int i = 0; i < message.length(); i += mtu) {
            int end = Math.min(i + mtu, message.length());
            boolean mf = end < message.length();
            packets.add(new Packet(seq++, message.substring(i, end), mf));
        }
        return packets;
    }

    private String reassemblePackets(List<Packet> packets) {
        packets.sort(Comparator.comparingInt(Packet::getSeqNo));
        StringBuilder reassembled = new StringBuilder();
        for (Packet p : packets) {
            reassembled.append(p.getPayload());
        }
        return reassembled.toString();
    }
}
