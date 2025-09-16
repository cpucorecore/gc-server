package com.sky;

import io.ipfs.api.IPFS;
import io.ipfs.cid.Cid;
import io.ipfs.multihash.Multihash;

import java.io.IOException;
import java.util.List;

public class IPFSClient {
    public static void main(String[] args) throws IOException {
        System.out.println("IPFS Client");
        IPFS ipfs = new IPFS("/ip4/127.0.0.1/tcp/5001");
        List<Multihash> x =ipfs.refs.local();
        for (Multihash multihash : x) {
            System.out.println(multihash);
        }

        Multihash mh = Cid.fromBase58("QmTZCiKTBY6bqr5Z2bDm2ehAoesGww7zpPRPELvoETeTRN");
        List<Multihash> refs = ipfs.refs(mh, true);
        refs.size();
        for (Multihash ref : refs) {
            System.out.println(ref);
        }
        System.out.println("+++++++++++++++++++++++++++++++");
        System.out.printf("size=%d\n", refs.size());
        Cid cid = Cid.decode("QmTZCiKTBY6bqr5Z2bDm2ehAoesGww7zpPRPELvoETeTRN");
        byte[] xxx = ipfs.dag.get(cid);



        System.out.println(new String(xxx));
    }
}
