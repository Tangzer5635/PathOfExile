package models.facades;

import models.daos.*;
import models.entities.Challenge;
import models.entities.FactoryEntities;
import models.entities.League;
import models.entities.Personnage;
import models.exception.EntityExeption;
import models.references.LabySpecialite;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class ModelImpl implements IModel {

    private final ChallengeDao challengeDao = new ChallengeDaoImpl();
    private final PersonnageDao personnageDao = new PersonnageDaoImpl();
    private final LeagueDao leagueDao = new LeagueDaoImpl();

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public ModelImpl() {
        init();
    }

    private <T> List<T> toList(Iterable<T> iterable) {
        List<T> list = new ArrayList<>();
        iterable.forEach(list::add);
        return list;
    }

    public Challenge findBestChallenge() {
        return toList(challengeDao.readAll())
                .stream()
                .max(Comparator.comparingInt(Challenge::getRewardPoints))
                .orElse(null);
    }

    public void saveLeague(League l) {
        leagueDao.create(l);
    }

    public Set<Personnage> findAllPersonnages() {
        return new HashSet<>(toList(personnageDao.readAll()));
    }

    public void saveChallenge(Challenge c) {
        challengeDao.create(c);
    }

    public Set<LabySpecialite> findTopThreeBestBuild(League l) {
        return l.getClassement()
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .map(e -> e.getKey().getBuild())
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public Set<Challenge> findAllChallenges() {
        return new HashSet<>(toList(challengeDao.readAll()));
    }

    public Map<League, Long> findRewardPointsByLeague() {
        return toList(leagueDao.readAll())
                .stream()
                .collect(Collectors.toMap(
                        league -> league,
                        league -> league.getLesChallenges()
                                .stream()
                                .mapToLong(Challenge::getRewardPoints)
                                .sum()
                ));
    }

    public void savePersonnage(Personnage p) {
        personnageDao.create(p);
    }

    public Map<League, Set<LabySpecialite>> findBestBuildByLeague() {
        return toList(leagueDao.readAll())
                .stream()
                .collect(Collectors.toMap(league -> league, this::findTopThreeBestBuild));
    }

    public Set<League> findAllLeagues() {
        return new HashSet<>(toList(leagueDao.readAll()));
    }

    public void init() {
        List<String> init = new ArrayList<>();
        init.add("LEAGUE;Crucible;07/04/2023;");
        init.add("CHALLENGE;Beginner's Basics;Complete each of the following tasks.;3;");
        init.add("CHALLENGE;Melted Machinations;Complete each of the following encounters.;4;");
        init.add("CHALLENGE;Peddler's Produce I;Complete vendor recipes to receive each of the following items. A vendor recipe is when you trade a specific combination of items to a vendor, not when you buy items from their purchase screen.;4;");
        init.add("CHALLENGE;Act Adversaries I;Complete each of the following encounters.;5;");
        init.add("CHALLENGE;Dangerous Deeds;Complete each of the following encounters.;4;");
        init.add("CHALLENGE;Spreading Strength;Fully allocate Crucible Passive Skill Trees on items that have the following maximum depths.;3;");
        init.add("CHALLENGE;Act Adversaries II;Complete each of the following encounters.;5;");
        init.add("CHALLENGE;Pantheonic Prowess;Unlock all of the Pantheon Powers.;12;");
        init.add("CHALLENGE;Abhorrent Abysses;Complete each of the following Abyss encounters.;4;");
        init.add("CHALLENGE;Essential Essences;Complete each of the following Essence encounters.;8;");
        init.add("PERSONNAGE;1;melounie_no_practice;Pathfinder;100;");
        init.add("PERSONNAGE;2;Solt_no_practice;Occultist;100;");
        init.add("PERSONNAGE;3;Misha_no_practice;Guardian;100;");
        init.add("PERSONNAGE;4;Golandec_no_practice;Deadeye;100;");
        init.add("PERSONNAGE;5;LiveOnTwitchTV;Champion;100;");
        init.add("PERSONNAGE;6;MicsTalamoaning;Deadeye;100;");
        init.add("PERSONNAGE;7;ChuTalamoaning;Guardian;100;");
        init.add("PERSONNAGE;8;Enzyme_FocusNonslaught;Guardian;100;");
        init.add("PERSONNAGE;9;Arwolf_FocusNonslaught;Elementalist;100;");
        init.add("PERSONNAGE;10;Beanies_FocusNonslaught;Deadeye;100;");
        init.add("PERSONNAGE;11;sbb_cf;Champion;100;");
        init.add("PERSONNAGE;12;TR_MAINS_GIGA_CLOWN;Pathfinder;100;");
        init.add("PERSONNAGE;13;XSE;Trickster;100;");
        init.add("PERSONNAGE;14;Rudo_StanceChangeChange;Champion;100;");
        init.add("PERSONNAGE;15;SHKOOSS;Champion;100;");
        init.add("PERSONNAGE;16;DeathIsTheOnlyAdventure;Gladiator;100;");
        init.add("PERSONNAGE;17;DDD_EZA_XSE;Gladiator;100;");
        init.add("PERSONNAGE;18;uhdSTOFASTINKER;Champion;100;");
        init.add("PERSONNAGE;19;DAD_DICK_NICE_GUY;Trickster;100;");
        init.add("PERSONNAGE;20;CloudConnected;Juggernaut;100;");
        init.add("LEAGUE;Blight;06/09/2019;09/12/2019;");
        init.add("CHALLENGE;Complete these Encounters I;Complete each of the following Encounters;5;");
        init.add("CHALLENGE;Build Blight Towers I;Build each of the following Blight Towers.;6;");
        init.add("CHALLENGE;Complete Vendor Recipes;Complete vendor recipes to receive each of the following items.;10;");
        init.add("CHALLENGE;Defeat these Act Bosses II;Defeat each of the following Unique Bosses.;5;");
        init.add("CHALLENGE;Defeat Blight Rare Monsters;Defeat each of the following Rare Blight Monsters;77;");
        init.add("CHALLENGE;Defeat Elder Guardians and Elder;Defeat The Elder and each of his Guardians.;5;");
        init.add("CHALLENGE;Defeat Rogue Exiles;Defeat each of the following Rogue Exiles;22;");
        init.add("CHALLENGE;Craft Modifiers;Use the Crafting Bench to craft a modifier on the following item slots.;12;");
        init.add("CHALLENGE;Turn in Divination Cards;Turn in Divination Cards which specifically grant each of the following reward types.;7;");
        init.add("CHALLENGE;Complete Blight Encounters II;Complete each of the following Encounters.;4;");
        init.add("PERSONNAGE;1;HavocZM;Deadeye;100;");
        init.add("PERSONNAGE;2;WhereIsMyPiscator;Deadeye;100;");
        init.add("PERSONNAGE;3;Bane_NoBeyondNoFun;Guardian;100;");
        init.add("PERSONNAGE;4;Estoydoramio;Assassin;100;");
        init.add("PERSONNAGE;5;Ontop_Blight;Raider;100;");
        init.add("PERSONNAGE;6;BOO_ONE_SHOT;Raider;100;");
        init.add("PERSONNAGE;7;Falling_Blight;Deadeye;100;");
        init.add("PERSONNAGE;8;IceColdBlight;Occultist;100;");
        init.add("PERSONNAGE;9;BlindToYou;Slayer;100;");
        init.add("PERSONNAGE;10;BB_Blight;Necromancer;100;");
        init.add("PERSONNAGE;11;PaZam_NoBeyondNoFun;Inquisitor;100;");
        init.add("PERSONNAGE;12;Sharps;Deadeye;100;");
        init.add("PERSONNAGE;13;KittymancerDerp;Necromancer;100;");
        init.add("PERSONNAGE;14;Opyat_saporchu_autistu;Ascendant;100;");
        init.add("PERSONNAGE;15;Sarkasmos_Dead;Assassin;100;");
        init.add("PERSONNAGE;16;LumoTowerSlave;Occultist;100;");
        init.add("PERSONNAGE;17;towerZ_Aura;Ascendant;100;");
        init.add("PERSONNAGE;18;karaluch_blight;Necromancer;100;");
        init.add("PERSONNAGE;19;SCUFFED_GAME_AT_BEST;Assassin;100;");
        init.add("PERSONNAGE;20;BatteryDrainme;Trickster;100;");
        init.add("LEAGUE;The Forbidden Sanctum;09/12/2022;07/04/2023;");
        init.add("CHALLENGE;Complete Delirium Encounters I;Complete each of the following Encounters.;3;");
        init.add("CHALLENGE;Complete these Quests;Complete each of the following quests.;5;");
        init.add("CHALLENGE;Defeat these Act Bosses I;Defeat each of the following Unique Act Bosses.;5;");
        init.add("CHALLENGE;Complete these Encounters III;Complete each of the following Encounters.;4;");
        init.add("CHALLENGE;Use Essences;Use Essences on each of the following item slots.;9;");
        init.add("CHALLENGE;Defeat these Act Bosses III;Defeat each of the following Unique Act Bosses.;5;");
        init.add("CHALLENGE;Defeat Delirium Monsters;Defeat Rage, Spite, Disgust, Malice, Fury and Turmoil Delirium monsters at each of the following rarities.;3;");
        init.add("CHALLENGE;Defeat the Conquerors of the Atlas;Defeat each of the following Conquerors of the Atlas.;5;");
        init.add("CHALLENGE;Complete Vendor Recipes Unique;Complete vendor recipes to receive each of the following items.;8;");
        init.add("CHALLENGE;Craft items using Currencies;Use each of the following currencies to add or modify modifiers on items.;8;");
        init.add("CHALLENGE;Turn in Divination Cards I;Turn in Divination Cards which specifically grant each of the following reward types.;6;");
        init.add("PERSONNAGE;1;AAAAAAAA;Deadeye;100;");
        init.add("PERSONNAGE;2;karaluch_ritual;Necromancer;100;");
        init.add("PERSONNAGE;3;AuraStacker;Ascendant;100;");
        init.add("PERSONNAGE;4;Spleexzblast;Assassin;100;");
        init.add("PERSONNAGE;5;blindgaming;Necromancer;100;");
        init.add("PERSONNAGE;6;DnilB_Dede;Guardian;100;");
        init.add("PERSONNAGE;7;WORD_DOT_EXE;Trickster;100;");
        init.add("PERSONNAGE;8;Ric_Flair__Wooooooooooo;Trickster;100;");
        init.add("PERSONNAGE;9;OxirityZoom;Assassin;100;");
        init.add("PERSONNAGE;10;jimjimRitual;Assassin;100;");
        init.add("PERSONNAGE;11;Tomtex;Occultist;100;");
        init.add("PERSONNAGE;12;AURA_WWWWWWWWWWWWW;Necromancer;100;");
        init.add("PERSONNAGE;13;CravingCoCnVaalTorture;Assassin;100;");
        init.add("PERSONNAGE;14;EchPowerPointSimulator;Ascendant;100;");
        init.add("PERSONNAGE;15;Daybit?TeamPoorjoys;Ascendant;100;");
        init.add("PERSONNAGE;16;CARRY_WWWWWWWWWWWW;Trickster;100;");
        init.add("PERSONNAGE;17;QbenTRR;Assassin;100;");
        init.add("PERSONNAGE;18;Mlnor;Assassin;100;");
        init.add("PERSONNAGE;19;Shrps;Deadeye;100;");
        init.add("PERSONNAGE;20;Falling_Ritual;Slayer;100;");
        initialisation(init);
    }

    public void initialisation(List<String> init) {
        League currentLeague = null;
        for (String line : init) {
            String[] parts = line.split(";");
            try {
                switch (parts[0]) {
                    case "LEAGUE" -> {
                        LocalDate dateDebut = LocalDate.parse(parts[2].trim(), FORMATTER);
                        LocalDate dateFin = (parts.length > 3 && !parts[3].isBlank())
                                ? LocalDate.parse(parts[3].trim(), FORMATTER)
                                : null;
                        currentLeague = FactoryEntities.fabriquerLeague(parts[1].trim(), dateDebut, dateFin);
                        leagueDao.create(currentLeague);
                    }
                    case "CHALLENGE" -> {
                        Challenge challenge = FactoryEntities.fabriquerChallenge(
                                parts[1].trim(),
                                parts[2].trim(),
                                Integer.parseInt(parts[3].trim())
                        );
                        challengeDao.create(challenge);
                        if (currentLeague != null) {
                            currentLeague.ajouterChallenge(challenge);
                        }
                    }
                    case "PERSONNAGE" -> {
                        LabySpecialite build = LabySpecialite.valueOf(parts[3].trim().toUpperCase());
                        Personnage personnage = FactoryEntities.fabriquerPersonnage(
                                parts[2].trim(),
                                                        build,
                                Integer.parseInt(parts[4].trim())
                                                );
                        personnageDao.create(personnage);
                        if (currentLeague != null) {
                            currentLeague.ajouterPersonnage(personnage, Integer.parseInt(parts[1].trim()));
                        }
                    }
                }
            } catch (EntityExeption e) {
                System.err.println("Erreur initialisation : " + e.getMessage());
            }
        }
    }
}