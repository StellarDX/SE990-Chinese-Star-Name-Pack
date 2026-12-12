// Object * g UMa  ---  Double or Multiple Star  ---  OID=@529551   (@@7115,0)  ---  coobox=1847 
// Object types: Double or Multiple Star,High Proper Motion Star,Double or Multiple Star,Near-IR Source (λ < 3 µm),Variable Star,Star,Infra-Red Source,UV-emission Source,X-ray Source 
Remove "Alcor A" {ParentBody "Alcor"}
Remove "Alcor B" {ParentBody "Alcor"}
Star "Alcor A"
{
	DateUpdated     "2026-12-11"
	ParentBody      "g UMa"
	Class           "A5V"
	AbsMagn         2.00
	MassSol         1.842
	DimensionsSol   (4.004, 3.446, 4.004)
	LumBol          13.98
	Teff            7556
	Temperature     (7556, 8985, 7556)
	Age             0.422

	BinaryOrbit     
	{
		Period          108.420
		Separation      27.8124830659377 // 1.110 asec
		PositionAngle   207
	}
}

Star "Alcor B"
{
	DateUpdated     "2024-05-04"
	ParentBody      "g UMa"
	Class           "M3-4V"
	MassSol         0.25
	Age             0.5
}

// Object * alf UMa  ---  Spectroscopic Binary  ---  OID=@486427   (@@4646,1)  ---  coobox=3367 
// Object types: Double or Multiple Star,Spectroscopic Binary,Double or Multiple Star,Variable Star,High Proper Motion Star,Near-IR Source (λ < 3 µm),Star,Infra-Red Source,UV-emission Source 
// NoirLab: https://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HIP&number=54061
Remove "Dubhe A" {ParentBody "Dubhe"}
Remove "Dubhe B" {ParentBody "Dubhe"}
Barycenter "ALF UMa ABD"
{
	ParentBody      "ALF UMa"
	BinaryOrbit     
	{
		Period          587886
		Separation      14368.875120054936 // 381.35 asec (Simbad)
		PositionAngle   204
	}
}

Barycenter "ALF UMa AB"
{
	ParentBody      "ALF UMa ABD"
	BinaryOrbit     
	{
		Period          4812
		Separation      520.3466464740239 // 13.81 asec (Simbad)
		PositionAngle   181
	}
}

// Object * alf UMa A  ---  High Proper Motion Star  ---  OID=@486367   (@@4641,12)  ---  coobox=3367 
// Object types: High Proper Motion Star,Double or Multiple Star,Star 
Star "ADS 8035 A/BD+62 1161A/CSI+62 1161 2/WDS J11037+6145A/PMSC 10576+6217A/TYC 4146-1274-1/ALF UMa A/HD 95689A/CCDM J11037+6145A"
{
	DateUpdated     "2026-12-11"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              11 3 43.668632
	Dec             61 45 3.72003
	ParentBody      "ALF UMa AB"
	Class           "K0III"
	AbsMagn         -0.94
	MassSol         3.38
	RadSol          27.33
	LumBol          339
	Teff            4810
	FeH             -0.15
	RotationPeriod  11833.8472405044 // 1.35 yrs
	Age             0.280

	BinaryOrbit     
	{
		Period          44.083
		Separation      22.12
		Eccentricity    0.4401
		Inclination     168.95
		AscendingNode   177.8
		Epoch           2468442
		ArgOfPericenter 222.0
		MeanAnomaly     0
	}
}

// Object * alf UMa B  ---  High Proper Motion Star  ---  OID=@486368   (@@4641,13)  ---  coobox=3367 
// Object types: High Proper Motion Star,Variable Star,Double or Multiple Star,Star 
Star "ADS 8035 B/BD+62 1161B/CSI+62 1161 3/NSV 5071/WDS J11037+6145B/PMSC 10576+6217B/ALF UMa B/HD 95689B/CCDM J11037+6145B/TYC 4146-1274-2"
{
	DateUpdated     "2026-12-11"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              11 3 43.598848
	Dec             61 45 3.14311
	ParentBody      "ALF UMa AB"
	Class           "A5V"
	AbsMagn         1.14
	MassSol         2.19
}

// Object Gaia DR3 862234033499968640  ---  High Proper Motion Star  ---  OID=@18103350   (@@-1,255)  ---  coobox=3367 
// Object types: High Proper Motion Star,Star 
// 丹霞：由于D与AB为光学伴星的可能性仍有40%，因此不能确定两者就是存在物理关系
Star "Gaia DR3 862234033499968640"
{
	DateUpdated     "2026-12-11"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              11 3 44.0454942702
	Dec             61 44 50.177184871
	Parallax        25.2227
	ParentBody      "ALF UMa ABD"
	Class           ""
	// Measures     
	//AbsMagn          // +0
	MassSol         0.1465
	RadSol          0.165
	LumBol          0.002828247359588999 // 计算的值
	Teff            3277 // Gaia DR4
	FeH             -0.793
	Age             3.5481338923357545843321870226449 // log(Age) = 9.55
}

// Object HD 95638  ---  Spectroscopic Binary  ---  OID=@486473   (@@4648,13)  ---  coobox=3367 
// Object types: Spectroscopic Binary,High Proper Motion Star,Spectroscopic Binary,Near-IR Source (λ < 3 µm),Star,X-ray Source 
Barycenter "TIC 99842694/Gaia DR3 861857244610039552/2E 2385/SBC9 647/AG+61 717/AGKR 9908/BD+62 1160/FK5 4976/GC 15179/GCRV 61796/GEN# +1.00095638/GSC 04146-00354/HD 95638/N30 2597/PPM 17700/SAO 15379/SBC7 420/SKY# 21114/TYC 4146-354-1/UBV 10087/UBV M 16727/uvby98 100095638/2MASS J11032187+6139156/1E 1100.2+6155/1RXS J110322.3+613917/2E 1100.2+6155/RX J1103.3+6139/[ZEH2003] RX J1103.3+6139 1/Gaia DR1 861857240313999232/WEB 9771/Gaia DR2 861857244610039552"
{
	DateUpdated     "2026-12-11"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              11 3 21.8554963944
	Dec             61 39 15.34909878
	Parallax        25.5111
	AppMagn         7.15
	ParentBody      "ALF UMa"
	Class           "F7V"
}

Star "HD 95638 A"
{
	DateUpdated     "2026-12-11"
	ParentBody      "HD 95638"
	Class           "F7V"
	AbsMagn         4.183395925669605 // +250E-6
	MassSol         1.081
	RadSol          1.1355
	LumBol          1.7497266240043292 // 计算的值
	Teff            6230 // Gaia DR4
	FeH             -0.110
	Age             3.2173625326955988179376822896107 // log(Age) = 9.5075

	BinaryOrbit // SB9_647 1987A&A...171..157M
	{
		PeriodDays      6.0336
		Separation      0.07418990203466465 // 1.969 mas
		Eccentricity    0.000
		Inclination     0.0
		AscendingNode   0.0
		Epoch           2444597.598
		ArgOfPericenter 180
		MeanAnomaly     0
	}
}

Star "HD 95638 B"
{
	DateUpdated     "2026-12-11"
	ParentBody      "HD 95638"
	Class           ""
	MassSol         0.37
}

// Object * gam UMa  ---  Emission-line Star  ---  OID=@550487   (@@5344,0)  ---  coobox=3393 
// Object types: High Proper Motion Star,Double or Multiple Star,Emission-line Star,Variable Star,Near-IR Source (λ < 3 µm),Star,Infra-Red Source,UV-emission Source,X-ray Source 
Star "GAM UMa A"
{
	DateUpdated     "2026-12-11"
	ParentBody      "GAM UMa"
	Class           "A0Ve"
	AbsMagn         0.4
	MassSol         2.412
	DimensionsSol   (6.77, 4.372, 6.77)
	LumBol          44.57
	Teff            6751
	Temperature     (6751, 10520, 6751)
	RotationPeriod  21.294907798406427130254181488202 // 386 Km/s
	Age             0.333

	BinaryOrbit     
	{
		Period          20.5
		Separation      11.7318675833659 // 0.460 asec
		Eccentricity    0.3
		Inclination     51
		AscendingNode   6
		Epoch           2445700.658217603806406
		ArgOfPericenter 5
		MeanAnomaly     0
	}
}

Star "GAM UMa B"
{
	DateUpdated     "2026-12-11"
	ParentBody      "GAM UMa"
	Class           "K2V"
	MassSol         0.79
	RadSol          0.919
	LumBol          0.397
	Teff            4780
}

// Object * del UMa  ---  High Proper Motion Star  ---  OID=@531922   (@@5674,2)  ---  coobox=1981 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Mid-IR Source (3 to 30 µm),Double or Multiple Star,Variable Star,Star,Infra-Red Source,UV-emission Source 
Star "DEL UMa A"
{
	DateUpdated     "2026-12-11"
	ParentBody      "DEL UMa"
	Class           "A2Vn"
	AbsMagn         1.39
	MassSol         2.062
	DimensionsSol   (5.024, 3.842, 5.024)
	LumBol          23
	Teff            6909
	Temperature     (6909, 10030 , 6909)
	Age             0.414
}

// Object * zet01 UMa  ---  Spectroscopic Binary  ---  OID=@529550   (@@7109,9)  ---  coobox=1847 
// Object types: Near-IR Source (λ < 3 µm),Mid-IR Source (3 to 30 µm),Spectroscopic Binary,Double or Multiple Star,Variable Star,Star,UV-emission Source 
Remove "Mizar A" {ParentBody "Mizar"}
Remove "Mizar B" {ParentBody "Mizar"}
Remove "Mizar Aa" {ParentBody "Mizar A"}
Remove "Mizar Ab" {ParentBody "Mizar A"}
Remove "Mizar Ba" {ParentBody "Mizar B"}
Remove "Mizar Bb" {ParentBody "Mizar B"}
Barycenter "ZET1 UMa/GJ 3783/Gaia DR3 1563590579347125632/2MASS J13235563+5455292/UCAC4 725-051078/PLX 3062/SBC9 764/ZET UMa A/79 UMa A/ADS 8891 A/AG+55 884/CCDM J13240+5456AB/CEL 4252/CSI+55 1598 1/CSV 101381/FK5 497/GC 18133/GCRV 7958/HD 116656/HGAM 622/HR 5054/N30 3065/NSV 6224/PMC 90-93 353/PPM 34007/ROT 3516/SAO 28737/SBC7 485/SKY# 24722/SV* ZI 1000/TYC 3850-1385-1/UBV 12100/[HFE83] 949/WDS J13239+5456Aa,Ab/** STF 1744A/Renson 33650/BD+55 1598A/** PEA 1/WDS J13239+5456A/WISE J132355.98+545527.5/PMSC 13199+5527A/PMSC 13199+5527Aab/Mizar A/WEB 11538/GEN# +1.00116656"
{
	ParentBody      "HIP 65378"
	BinaryOrbit     
	{
		Period          2777
		Separation      380
	}
}

Star "ZET1 UMa A"
{
	DateUpdated     "2024-05-04"
	ParentBody      "ZET1 UMa"
	Class           "A2Vp"
	AbsMagn         0.32
	MassSol         2.2224
	RadSol          2.4
	LumBol          33.3
	Teff            9000
	Age             0.370

	BinaryOrbit     
	{
		PeriodDays      20.5386
		Separation      0.260222140099878 // 9.83 mas
		Eccentricity    0.5415
		Inclination     60.5
		AscendingNode   106.0
		Epoch           2454536.9904
		ArgOfPericenter 285.27
		MeanAnomaly     0
	}
}

Star "ZET1 UMa B"
{
	DateUpdated     "2024-05-04"
	ParentBody      "ZET1 UMa"
	Class           "A2Vp"
	MassSol         2.2381
	RadSol          2.4
	LumBol          33.3
	Teff            9000
}

// Object * zet02 UMa  ---  Spectroscopic Binary  ---  OID=@529536   (@@7101,5)  ---  coobox=1847 
// Object types: High Proper Motion Star,Mid-IR Source (3 to 30 µm),Double or Multiple Star,Near-IR Source (λ < 3 µm),Spectroscopic Binary,Variable Star,Star 
Barycenter "ZET2 UMa/GJ 3784/Gaia DR3 1563590510627624064/TIC 159190005/ZET UMa B/79 UMa B/ADS 8891 B/BD+55 1598B/CCDM J13240+5456C/CSI+55 1598 2/CSV 101382/GC 18134/GCRV 7959/HD 116657/HR 5055/ROT 3563/SAO 28738/SBC7 486/SKY# 24723/UBV 12101/2MASS J13235629+5455183/WDS J13239+5456B/Renson 33660/TYC 3850-1386-1/WISE J132356.60+545515.1/SBC9 765/PMSC 13199+5527B/PMSC 13199+5527Bab/Mizar B/uvby98 100116657/GEN# +1.00116657/WEB 11539/Gaia DR2 1563590510625852544"
{
	ParentBody      "HIP 65378"
}

Star "ZET2 UMa A"
{
	DateUpdated     "2026-12-11"
	ParentBody      "ZET2 UMa"
	Class           "kA1h(eA)mA7IV-V"
	AbsMagn         1.96
	MassSol         1.85
	RadSol          1.8
	LumBol          13.7
	Teff            8280

	BinaryOrbit     
	{
		PeriodDays      175.06
		Separation      0.786837792385469 // 29.849 mas
		Eccentricity    0.56
		Inclination     0.0
		AscendingNode   0.0
		Epoch           2458175.9
		ArgOfPericenter 173.1
		MeanAnomaly     0
	}
}

Star "ZET2 UMa B"
{
	ParentBody      "ZET2 UMa"
	Class           ""
	MassSol         0.25
}

// Object * eta UMa  ---  High Proper Motion Star  ---  OID=@566010   (@@8515,0)  ---  coobox=1860 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Mid-IR Source (3 to 30 µm),Variable Star,Star,Infra-Red Source,UV-emission Source 
Star "ETA UMa A"
{
	DateUpdated     "2026-12-11"
	ParentBody      "ETA UMa"
	Class           "B3V"
	AbsMagn         -0.67
	MassSol         5.071
	DimensionsSol   (5.788, 5.33, 5.788)
	LumBol          574
	Teff            16329
	Temperature     (16329, 17720, 16329)
	RotationPeriod  350.4 // 14.6 (equatorial) days, 15.6 (polar) days
	Age             0.006
}