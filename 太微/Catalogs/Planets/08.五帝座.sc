// Object HD 102660  ---  Spectroscopic Binary  ---  OID=@1863921   (@@38311,7)  ---  coobox=13172 
// Object types: Spectroscopic Binary,High Proper Motion Star,Near-IR Source (λ < 3 µm),Star,UV-emission Source,X-ray Source 
Star "HD 102660 A"
{
	DateUpdated     "2026-12-12"
	ParentBody      "HD 102660"
	Class           "A2.5hF1mF3"
	AbsMagn         2.0725255493606265 // -0.001
	MassSol         1.815
	RadSol          1.9475
	LumBol          10.689879309301114 // 计算的值
	Teff            7479 // Gaia DR4
	FeH             0.416
	Age             0.616595001861481 // log(Age) = 8.79

	BinaryOrbit // Gaia DR4 OrbitalAlternative
	{
		PeriodDays      2.7818466292894146
		Separation      0.05368250573497828 // 0.276526363932488 mas (A)
		Eccentricity    0.37272364339758124
		Inclination     49.62659185870278
		AscendingNode   125.35339504439918
		Epoch           2457936.4602832184189367 // 2017.5 + 0.1884064511189367 d
		ArgOfPericenter 273.2260846421213
		MeanAnomaly     0
	}
}

Star "HD 102660 B"
{
	ParentBody      "HD 102660"
	Class           ""
	MassSol         0.8519483293711326 // 根据主星轨道计算
}

// Object HD 102103  ---  High Proper Motion Star  ---  OID=@1845203   (@@38317,5)  ---  coobox=13171 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Double or Multiple Star,Star,Infra-Red Source 
Star "HD 102103 A"
{
	DateUpdated     "2024-05-05"
	ParentBody      "HD 102103"
	Class           "K3III_CN+2"
	AbsMagn         0.112 // 计算的值
	MassKg          2.89044041237192e+30 // log(g) = 2.078 cm/s^2
	RadSol          18.25 // Gaia DR3
	LumBol          122.391621396937 // 计算的值
	Teff            4494
	FeH             -0.293

	BinaryOrbit     
	{
		Separation      23237.9379025491 // 121.23 asec
	}
}

// Object UCAC2 36827134  ---  High Proper Motion Star  ---  OID=@8584427   (@@-1,255)  ---  coobox=13171 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Mid-IR Source (3 to 30 µm),Double or Multiple Star,Star 
Star "UCAC2 36827134/Gaia DR3 3923928167970730240/WISEA J114515.24+141735.4/TIC 82597227/UCAC3 209-113235/UCAC4 522-051591/2MASS J11451529+1417354/WISE J114515.25+141735.6/** GWP 1662B/WDS J11452+1416B/Gaia DR2 3923928167970730240"
{
	DateUpdated     "2024-05-05"
	ParentBody      "HD 102103"
	Parallax        5.0469
	AppMagn         11.98
	Class           ""
	AbsMagn         5.5 // 计算的值
	MassKg          1.63773178545624e+30 // log(g) = 4.442 cm/s^2
	RadSol          0.9034461 // Gaia DR3
	LumBol          0.65641225808084 // 计算的值
	Teff            5466
	FeH             -0.08
}

// Object * o Leo  ---  Spectroscopic Binary  ---  OID=@1863983   (@@38721,8)  ---  coobox=13173 
// Object types: Spectroscopic Binary,Near-IR Source (λ < 3 µm),Double or Multiple Star,Star,UV-emission Source 
Star "95 Leo A"
{
	DateUpdated     "2026-12-12"
	ParentBody      "95 Leo"
	Class           "A3V"
	AbsMagn         -0.12928300082366126 // -0.0995
	MassSol         2.525
	RadSol          5.05
	LumBol          89.11992225090657 // 计算的值
	Teff            7892 // Gaia DR4
	FeH             0.123
	Age             0.6382634861905483 // log(Age) = 8.805

	BinaryOrbit // Gaia DR4 Orbital-Elliptical
	{
		PeriodDays      851.6592052093065
		Separation      2.4763858701533694 // 1.8443985680677837 mas (A)
		Eccentricity    0.2552571859677811
		Inclination     112.35945548581499
		AscendingNode   43.10958719219462
		Epoch           2458010.98170501139884 // 2017.5 + 74.70982824409884 d
		ArgOfPericenter 143.00075132975851
		MeanAnomaly     0
	}
}

Star "95 Leo B"
{
	ParentBody      "95 Leo"
	Class           ""
	MassSol         0.268224812567226 // 根据主星轨道计算
}

// Object HD 102910  ---  High Proper Motion Star  ---  OID=@1864309   (@@38322,7)  ---  coobox=13182 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Double or Multiple Star,Star 
Star "HD 102910 A"
{
	DateUpdated     "2026-12-12"
	ParentBody      "HD 102910"
	Class           "A5m"
	AbsMagn         2.6434382219513357 // +250E-6
	MassSol         1.59
	RadSol          1.5125
	LumBol          6.614883001806993 // 计算的值
	Teff            7527 // Gaia DR4
	FeH             0.093
	Age             0.31622776601683794 // log(Age) = 8.5

	BinaryOrbit     
	{
		Separation      820.432496741286 // 14.77 asec
	}
}

// Object HD 102910B  ---  High Proper Motion Star  ---  OID=@1864310   (@@38322,8)  ---  coobox=13182 
// Object types: High Proper Motion Star,Mid-IR Source (3 to 30 µm),Near-IR Source (λ < 3 µm),Double or Multiple Star,Star 
Star "HD 102910B/WISE J115055.09+121630.2/2MASS J11505520+1216299/UCAC4 512-051062/Gaia DR3 3919663883921160192/ADS 8320 B/CCDM J11509+1217B/CSI+13 2465 2/GEN# +1.00102910B/IDS 11458+1250 B/UBV 10661/WDS J11509+1217B/** HJ 1201B"
{
	ParentBody      "HD 102910"
	Parallax        18.0466
	Class           ""
	//AbsMagn          // +0.575
	MassSol         0.6975
	RadSol          0.661
	LumBol          0.14406609024100972 // 计算的值
	Teff            4374 // Gaia DR4
	FeH             0.090
	Age             4.4668359215096345 // log(Age) = 9.65
}