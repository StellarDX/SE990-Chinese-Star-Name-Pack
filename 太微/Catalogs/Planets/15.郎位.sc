// Object * 17 Com  ---  alpha2 CVn Variable  ---  OID=@1930345   (@@40042,0)  ---  coobox=13491 
// Object types: Chemically Peculiar Star,Double or Multiple Star,Variable Star,alpha2 CVn Variable,Near-IR Source (λ < 3 µm),Star,Star,Optical Source 
// NoirLab: https://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HIP&number=60904
Star "17 Com A"
{
	DateUpdated     "2024-05-06"
	ParentBody      "17 Com"
	Class           "B9VCrEu"
	AbsMagn         0.98 // 2.61 / 2.75
	MassSol         2.38
	RadSol          2.09
	LumBol          42.7
	Teff            10212 // 9309
	Age             0.101
}

// Object HD 108651  ---  Spectroscopic Binary  ---  OID=@1930006   (@@40025,3)  ---  coobox=13491 
// Object types: Spectroscopic Binary,Chemically Peculiar Star,Spectroscopic Binary,Mid-IR Source (3 to 30 µm),Near-IR Source (λ < 3 µm),Double or Multiple Star,Star,Optical Source 
// NoirLab: https://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HD&number=108651
Barycenter "HD 108651/LAMOST J122844.57+255405.8/HIP 60891/AP J12284457+2553575/Gaia DR3 3960724286666918016/WISEA J122844.54+255357.1/TIC 393808110/Cl* Melotte 111 AV 1808/Cl* Melotte 111 BOU 14/SBC9 727/AG+26 1276/BD+26 2353/GC 17007/GCRV 7502/GSC 01989-03208/HIC 60891/HR 4751/JP11 5070/PPM 101925/ROT 3938/SAO 82328/SBC7 464/SKY# 23342/TYC 1989-3208-1/UBV 11212/UBV M 41711/YZ 26 6132/[SS59] I 289/2MASS J12284457+2553575/Cl Melotte 111 145/Renson 31540/WEB 10836/Gaia DR2 3960724286666918016/** BU 1080B/IDS 12239+2628 B/ADS 8568 B/CCDM J12289+2554B/GEN# +5.21110145/WDS J12289+2555B/WISE J122844.56+255357.3/17 Com B"
{
	ParentBody      "17 Com"
	BinaryOrbit     
	{
		Epoch           2458119
		Separation      11169.2345606065 // 145.19 asec
		PositionAngle   251
	}
}

Barycenter "HD 108651 A"
{
	ParentBody      "HD 108651"
	BinaryOrbit     
	{
		Period          687.903
		Separation      112.341935174147 // 1.57 asec
		PositionAngle   175
	}
}

Star "HD 108651 Aa"
{
	DateUpdated     "2026-12-15"
	ParentBody      "HD 108651 A"
	Class           "kA2hA9VmF0"
	AbsMagn         2.46
	MassSol         1.74
	RadSol          1.7
	LumBol          8.9
	Teff            8068

	BinaryOrbit // Gaia DR3 SB1
	{
		PeriodDays      68.2893
		Separation      0.42087529136632534 // 5.471 mas
		Eccentricity    0.281
		Inclination     0.0
		AscendingNode   0.0
		Epoch           2457395.663
		ArgOfPericenter 85.0
		MeanAnomaly     0
	}
}

Star "HD 108651 Ab"
{
	ParentBody      "HD 108651 A"
	Class           ""
	MassSol         0.43
}

// Object HD 108651B  ---  Star  ---  OID=@15318955   (@@-1,255)  ---  coobox=13491 
// Object types: Double or Multiple Star,Star 
Star "HD 108651 B"
{
	DateUpdated     "2026-12-15"
	ParentBody      "HD 108651"
	Parallax        13.5493
	Class           ""
	MassSol         0.61
	RadSol          0.62
	LumBol          0.101
	Teff            4107
}

// Object * 13 Com  ---  alpha2 CVn Variable  ---  OID=@1929880   (@@39522,0)  ---  coobox=13490 
// Object types: alpha2 CVn Variable,Near-IR Source (λ < 3 µm),Variable Star,Star,UV-emission Source 
Star "13 Com A"
{
	DateUpdated     "2026-12-15"
	ParentBody      "13 Com"
	Class           "A3V"
	AbsMagn         0.38
	MassSol         2.83
	RadSol          3.37
	LumBol          55
	Teff            8846
	FeH             0.24
	RotationPeriod  708
	Age             0.429

	BinaryOrbit
	{
		Period          27.25
		Separation      15.27156434718511 // 0.170 asec
		Eccentricity    0.868
		Inclination     32.3
		AscendingNode   164.0
		Epoch           2458045.844536402
		ArgOfPericenter 95.1
		MeanAnomaly     0
	}
}

Star "13 Com B"
{
	ParentBody      "13 Com"
	Class           ""
	MassSol         1.9666529562539319 // 根据主星轨道计算
}

// Object * 12 Com  ---  Spectroscopic Binary  ---  OID=@1931055   (@@108913,7)  ---  coobox=13490 
// Object types: Variable Star,Near-IR Source (λ < 3 µm),Spectroscopic Binary,Double or Multiple Star,Star,Star,UV-emission Source,X-ray Source 
Star "12 Com A"
{
	DateUpdated     "2026-12-15"
	ParentBody      "12 Com"
	Class           "F6III"
	AbsMagn         0.55
	MassSol         2.64
	RadSol          8.36
	LumBol          56.2
	Teff            5300
	Age             0.533

	BinaryOrbit     
	{
		PeriodDays      396.4473
		Separation      1.7698232422129958 // 20.3358 mas
		Eccentricity    0.599483
		Inclination     64.8556
		AscendingNode   118.618
		Epoch           2446877.648
		ArgOfPericenter 100.162
		MeanAnomaly     0
	}
}

Star "12 Com B"
{
	DateUpdated     "2024-05-06"
	ParentBody      "12 Com"
	Class           "A3V"
	AbsMagn         1.05
	MassSol         2.05
	RadSol          2.5
	LumBol          30.2
	Teff            8500
}

// Object * 18 Com  ---  Star  ---  OID=@1931354   (@@40061,4)  ---  coobox=13497 
// Object types: Near-IR Source (λ < 3 µm),Spectroscopic Binary,Star,Infra-Red Source,UV-emission Source 
Star "18 Com A"
{
	DateUpdated     "2026-12-15"
	ParentBody      "18 Com"
	Class           "F5IV"
	AbsMagn         1.5589168134382863 // -500E-6
	MassSol         1.7275
	RadSol          3.4025
	LumBol          18.719622663865685 // 计算的值
	Teff            6509 // Gaia DR4
	FeH             0.149
	Age             1.9164610627353893 // log(Age) = 9.2825

	BinaryOrbit     
	{
		RefPlane        "Equator"
		SemiMajorAxis   214.602937
		Eccentricity    0.232789563
		Inclination     2.48103946
		AscendingNode   0
		ArgOfPericenter 11.3741843
		MeanAnomaly     110.43319
	}
}

Star "18 Com B"
{
	ParentBody      "18 Com"
	Class           "G9.3?"
}

// Object * 23 Com  ---  Double or Multiple Star  ---  OID=@1958021   (@@40064,0)  ---  coobox=13502 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Double or Multiple Star,Star,Infra-Red Source,UV-emission Source 
// NoirLab: https://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HIP&number=61394 
// (NoirLab说这个系统还有第三个成员位于距主星169.870秒处，质量为0.71太阳质量，但是Simbad和Wikipedia均未提及)
Star "23 Com A"
{
	DateUpdated     "2024-05-06"
	ParentBody      "23 Com"
	Class           "A0IV"
	AbsMagn         -0.08
	MassSol         2.15
	RadSol          3.0
	LumBol          104.00
	Teff            9675
	Age             0.210

	BinaryOrbit     
	{
		Period          33.04
		Separation      24.0275578450668 // 0.219 asec
		Eccentricity    0.898
		Inclination     109.7
		AscendingNode   24.3
		Epoch           2438622.264405228197575
		ArgOfPericenter 34.5
		MeanAnomaly     0
	}
}

Star "23 Com B"
{
	ParentBody      "23 Com"
	Class           ""
	MassSol         1.78
}

// Object * 26 Com  ---  Spectroscopic Binary  ---  OID=@1959343   (@@40720,2)  ---  coobox=13844 
// Object types: Spectroscopic Binary,High Proper Motion Star,Near-IR Source (λ < 3 µm),Spectroscopic Binary,Star,Infra-Red Source 
Star "26 Com A"
{
	DateUpdated     "2024-05-06"
	ParentBody      "26 Com"
	Class           "G9IIIb"
	AbsMagn         0.878 // 计算的值
	MassKg          3.87461313886362e+30 // log(g) = 2.717 cm/s^2
	RadSol          10.125 // Gaia DR3
	LumBol          56.989635154903 // 计算的值
	Teff            4984
	FeH             -0.088

	BinaryOrbit // 系统生成
	{
		RefPlane        "Equator"
		SemiMajorAxis   0.608616343
		Eccentricity    0.58059598
		Inclination     -1.27454257
		AscendingNode   0
		ArgOfPericenter 15.0288401
		MeanAnomaly     -74.3321668
	}
}

Star "26 Com B"
{
	ParentBody      "26 Com"
	Class           "F7.1?"
}

// Object * 2 Com A  ---  Star  ---  OID=@5475388   (@@-1,255)  ---  coobox=13824 
// Object types: Near-IR Source (λ < 3 µm),Double or Multiple Star,Star 
Star "TIC 157016177/Gaia DR3 3999857073730936448/WDS J12043+2128A/BD+22 2437A/HD 104827A/ADS 8406 A/Renson 30350/TYC 1444-2568-1/2 Com A/Gaia DR2 3999857073730936448/2MASS J12041660+2127329"
{
	DateUpdated     "2026-12-12"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              12 4 16.5985593024
	Dec             21 27 32.941945692
	Parallax        9.6109
	AppMagn         6.15
	ParentBody      "2 Com"
	Class           "F0IV-V"
	AbsMagn         0.9688202925217719 // -0.095
	MassSol         1.7275
	RadSol          3.1175
	LumBol          25.83013120110306 // 计算的值
	Teff            7370 // Gaia DR4
	FeH             -0.255
	Age             1.5240527537972908 // log(Age) = 9.183

	BinaryOrbit     
	{
		Separation      387.060617896955 // 3.72 asec
	}
}

// Object * 2 Com B  ---  Star  ---  OID=@11606348   (@@-1,255)  ---  coobox=13824 
// Object types: Near-IR Source (λ < 3 µm),Double or Multiple Star,Star 
Star "TIC 157016175/Gaia DR3 3999857073730936192/TYC 1444-2569-1/ADS 8406 B/BD+22 2437B/CSI+22 2437 3/GCRV 7243/HD 104827B/IDS 11592+2201 B/WDS J12043+2128B/2 Com B/WEB 10486/Gaia DR2 3999857073730936192/2MASS J12041640+2127312"
{
	DateUpdated     "2026-12-12"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              12 4 16.3778358528
	Dec             21 27 30.8579112
	Parallax        9.6205
	AppMagn         7.44
	ParentBody      "2 Com"
	Class           ""
	AbsMagn         2.256488219647501 // -0.0995
	MassSol         1.101
	RadSol          1.8425
	LumBol          7.558952010735911 // 计算的值
	Teff            7051 // Gaia DR4
	FeH             -0.995
	Age             4.050419451364931 // log(Age) = 9.6075
}