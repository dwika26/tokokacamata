package com.Member.All;

import com.Member.*;
public class Member extends MemberAbs {
    public Member(String nama, int poin) { super(nama, poin); }
    @Override
    public MemberType getType() { return MemberType.MEMBER; }
}
