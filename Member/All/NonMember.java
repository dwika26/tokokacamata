package com.Member.All;

import com.Member.*;
public class NonMember extends MemberAbs {
    public NonMember(String nama) { super(nama, 0); }
    @Override
    public MemberType getType() { return MemberType.NON_MEMBER; }
}
