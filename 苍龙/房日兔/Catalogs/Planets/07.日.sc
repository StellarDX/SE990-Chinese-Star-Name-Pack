// Object * kap Lib  ---  High Proper Motion Star  ---  OID=@2508576   (@@49679,11)  ---  coobox=16511 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Double or Multiple Star,Variable Star,Star,Infra-Red Source 
Star "KAP Lib A"
{
	DateUpdated     "2027-01-02"
	ParentBody      "KAP Lib"
	Class           "K5III"
	AbsMagn         -0.62
	MassSol         1.6
	RadSol          38
	LumBol          296
	Teff            3875
	FeH             -0.39

	BinaryOrbit // Gaia DR4 Orbital/Elliptical
	{
		PeriodDays      1169.5984744973584
		Separation      2.7391053615249463 // 5.9505557465655725 mas (A)
		Eccentricity    0.06355440030789967
		Inclination     116.51272412742074
		AscendingNode   21.968603748997463
		Epoch           2458484.5006649110751 // 2017.5 + 548.2287881437751 d
		ArgOfPericenter 98.70840212844426
		MeanAnomaly     0
	}
}

Star "KAP Lib B"
{
	ParentBody      "KAP Lib"
	Class           ""
	MassSol         0.40417322907769193 // 根据主星轨道计算
}
