// Object * sig Leo  ---  High Proper Motion Star  ---  OID=@1805652   (@@37499,4)  ---  coobox=13259 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Star,Infra-Red Source,UV-emission Source 
Star "SIG Leo A"
{
	DateUpdated     "2026-12-12"
	ParentBody      "SIG Leo"
	Class           "B9.5Vs"
	AbsMagn         -0.10
	MassSol         2.76
	RadSol          3.07
	LumBol          133
	Teff            11000
	FeH             0.0
	Age             0.293

	BinaryOrbit // 系统生成
	{
		RefPlane        "Equator"
		SemiMajorAxis   10.7498659
		Eccentricity    0.67152301
		Inclination     0.259807587
		AscendingNode   0
		ArgOfPericenter 86.3085891
		MeanAnomaly     -135.512821
	}
}

Star "SIG Leo B"
{
	ParentBody      "SIG Leo"
	Class           "A0.5?"
}

// Object * iot Leo  ---  Spectroscopic Binary  ---  OID=@1805243   (@@37491,0)  ---  coobox=13249 
// Object types: Spectroscopic Binary,Double or Multiple Star,Variable Star,High Proper Motion Star,Near-IR Source (λ < 3 µm),Spectroscopic Binary,Star,Infra-Red Source,UV-emission Source,X-ray Source 
// NoirLab: https://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HIP&number=55642
Remove "IOT Leo A" {ParentBody "IOT Leo"}
Remove "IOT Leo B" {ParentBody "IOT Leo"}
Barycenter "IOT Leo AB"
{
	ParentBody      "HIP 55642"
	BinaryOrbit     
	{
		Period          378997
		Separation      7861.268090478838 // 332.06 asec (Simbad)
		PositionAngle   346
	}
}

Star "IOT Leo A"
{
	DateUpdated     "2026-12-12"
	ParentBody      "IOT Leo AB"
	Class           "F4IV"
	AbsMagn         2.23
	MassSol         1.50
	RadSol          2.93
	LumBol          11.5
	Teff            6739
	FeH             0.06
	Age             1.7

	BinaryOrbit     
	{
		Period          186
		Separation      45.2178289314068 // 1.91 asec
		Eccentricity    0.53
		Inclination     128
		AscendingNode   235
		Epoch           2432844.132820512633771
		ArgOfPericenter 145
		MeanAnomaly     0
	}
}

// Object * iot Leo B  ---  High Proper Motion Star  ---  OID=@1805245   (@@37491,2)  ---  coobox=13249 
// Object types: High Proper Motion Star,Double or Multiple Star,Star 
Star "GJ 426.1 B/GJ 9359 B/ADS 8148 B/BD+11 2348B/CCDM J11239+1032B/CSI+11 2348 3/IDS 11187+1105 B/WDS J11239+1032B/** STF 1536B/TYC 858-1221-2/IOT Leo B/Gaia DR2 3915612630248615296/TIC 520725468"
{
	DateUpdated     "2026-12-12"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              11 23 49.9527326568
	Dec             10 37 8.227458552
	Parallax        41.6672
	AppMagn         10.674
	ParentBody      "IOT Leo AB"
	Class           "F3V"
	AbsMagn         4.88
	MassSol         1.29
}

// Object * iot Leo C  ---  High Proper Motion Star  ---  OID=@1805260   (@@37492,9)  ---  coobox=13249 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Double or Multiple Star,Star,Star,X-ray Source 
Barycenter "TIC 396915226/StKM 2-732/Gaia DR3 3915627198778363264/AP J11234995+1037079/LSPM J1123+1037/TYC 858-720-1/ASCC 952103/UCAC2 35579581/2MASS J11234995+1037079/USNO-B1.0 1006-00193848/BPM 87356/CNS5 2792/UCAC4 504-053128/PM J11238+1037/Gaia DR1 3915627194482947968/Gaia DR2 3915627198778363264/1RXS J112349.4+103640/IOT Leo C/** STF 1536C/WDS J11239+1032C"
{
	DateUpdated     "2026-12-12"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              11 23 49.9527326568
	Dec             10 37 8.227458552
	Parallax        41.6672
	AppMagn         10.674
	ParentBody      "HIP 55642"
	Class           "K6V"
}

Star "IOT Leo Ca"
{
	ParentBody      "IOT Leo C"
	Class           "K4V"
	AbsMagn         4.493971586110925 // +4.279 - 4.281
	MassSol         0.8875
	RadSol          0.8745
	LumBol          0.8981981993283898 // 计算的值
	Teff            6009 // Gaia DR4
	FeH             -0.450
	Age             4.3903586564094464719884407010333 // log(Age) = 9.6425

	BinaryOrbit // Gaia DR4 OrbitalAlternativeAcceleration
	{
		PeriodDays      2379.939355775435
		Separation      3.390465155331177 // 4.753718188776133 mas (A)
		Eccentricity    0.0889125572308515
		Inclination     110.02813431940761
		AscendingNode   15.473936692157292
		Epoch           2458308.3530847978157 // 2017.5 + 372.0812080305157 d
		ArgOfPericenter 172.9369552671679
		MeanAnomaly     0
	}
}

Star "IOT Leo Cb"
{
	ParentBody      "IOT Leo C"
	Class           ""
	MassSol         0.030470455109730708 // 根据主星轨道计算
}