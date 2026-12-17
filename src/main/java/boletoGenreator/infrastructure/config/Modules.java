package boletoGenreator.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.client.RestClient;

import boletoGenreator.infrastructure.controller.mapper.contracts.ContractPdfUseCase;
import boletoGenreator.infrastructure.repository.BankBilletsRepository;
import boletoGenreator.infrastructure.repository.UserIntegrityRepository;
import boletoGenreator.infrastructure.repository.adress.AdressRepository;
import boletoGenreator.infrastructure.repository.combos.ComboRepository;
import boletoGenreator.infrastructure.repository.contracts.ContractBilletsRepository;
import boletoGenreator.infrastructure.repository.contracts.ContractRepository;
import boletoGenreator.infrastructure.repository.permissions.PermissionRepository;
import boletoGenreator.infrastructure.repository.permissions.PermissionRoleRepository;
import boletoGenreator.infrastructure.repository.permissions.RolesRepository;
import boletoGenreator.infrastructure.repository.system.SystemRepository;
import boletoGenreator.infrastructure.repository.user.UserProfessionRepository;
import boletoGenreator.infrastructure.repository.user.UserRefreshTokenRepository;
import boletoGenreator.infrastructure.repository.user.UserRepository;
import boletoGenreator.infrastructure.repository.user.UserScoreRepository;
import boletoGenreator.useCases.impl.user.UserCustomRepository;
import boletoGenreator.useCases.impl.user.UserCustomRepositoryImpl;
import boletoGenreator.useCases.service.auth.RefreshUseCase;
import boletoGenreator.useCases.service.cep.FindCepUseCase;
import boletoGenreator.useCases.service.combos.ComboProfissionsUseCase;
import boletoGenreator.useCases.service.combos.ComboStateUseCase;
import boletoGenreator.useCases.service.contracts.InstallmentPdfUseCase;
import boletoGenreator.useCases.service.contracts.MakeContractUseCase;
import boletoGenreator.useCases.service.contracts.SimulationUseCase;
import boletoGenreator.useCases.service.inAndOut.LoginUseCase;
import boletoGenreator.useCases.service.inAndOut.register.FullRegisterUseCase;
import boletoGenreator.useCases.service.inAndOut.register.ResumeRegisterUseCase;
import boletoGenreator.useCases.service.jwt.JwtAuthorization;
import boletoGenreator.useCases.service.permissions.FindPermissionsUseCase;
import boletoGenreator.useCases.service.permissions.UpdatePermissionsRoleUseCase;
import boletoGenreator.useCases.service.users.GetUsersUseCase;
import boletoGenreator.useCases.service.users.SearchUsersUseCase;
import boletoGenreator.useCases.service.users.UserLimitsUseCase;
import boletoGenreator.useCases.service.users.UserPageUseCase;

@Configuration
public class Modules {

    //Configuration RestClient;
    @Bean
    public RestClient restClient(RestClient.Builder builder){
        return builder
               .baseUrl("http://localhost:8080")
               .build();
    }
    
    @Bean
    public LoginUseCase loginUseCase(UserRepository userRepository, JwtAuthorization jwtAuthorization, UserRefreshTokenRepository userRefreshTokenRepository, PermissionRepository permissionRepository){
        return new LoginUseCase(userRepository, jwtAuthorization, userRefreshTokenRepository, permissionRepository);
    }

    @Bean
    public ResumeRegisterUseCase resumeRegisterUseCase(UserRepository userRepository, AdressRepository adressRepository, UserRefreshTokenRepository userRefreshTokenRepository){
        return new ResumeRegisterUseCase(userRepository, adressRepository, userRefreshTokenRepository);
    }

    @Bean
    public FullRegisterUseCase fullRegisterUseCase(UserRepository userRepository, UserProfessionRepository userProfessionRepository, UserIntegrityRepository userIntegrityRepository, UserScoreRepository userScoreRepository){
        return new FullRegisterUseCase(userRepository, userProfessionRepository, userIntegrityRepository, userScoreRepository);
    }

    @Bean
    public MakeContractUseCase makeContractUseCase(UserRepository userRepository, BankBilletsRepository bankBilletsRepository, UserIntegrityRepository userIntegrityRepository, ContractBilletsRepository contractBilletsRepository, ContractRepository contractRepository, SystemRepository systemRepository){

        return new MakeContractUseCase(userRepository, bankBilletsRepository, userIntegrityRepository, contractBilletsRepository, contractRepository, systemRepository);
    }

    @Bean
    public SimulationUseCase simulationUseCase( UserRepository userRepository){
        return new SimulationUseCase( userRepository);
    }

    @Bean
    public UserCustomRepository userCustomRepository(JdbcTemplate jdbcTemplate){
        return new UserCustomRepositoryImpl(jdbcTemplate);
    }

    @Bean
    public ContractPdfUseCase contractPdfUseCase(UserCustomRepository userCustomRepository){

        return new ContractPdfUseCase(userCustomRepository);
    }

    @Bean
    public SearchUsersUseCase searchUsersUseCase(UserCustomRepository userCustomRepository){

        return new SearchUsersUseCase(userCustomRepository);
    }

    @Bean
    public UserPageUseCase userPageUseCase(UserRepository userRepository){
        return new UserPageUseCase(userRepository);
    }

    @Bean 
    public boletoGenreator.useCases.service.contracts.ContractInstallmentsUseCase contractInstallmentsUseCase (UserCustomRepository userCustomRepository){
        return new boletoGenreator.useCases.service.contracts.ContractInstallmentsUseCase(userCustomRepository);
    }

    @Bean 
    public ComboStateUseCase comboStateUseCase(ComboRepository
     coboStateRepository){
        return new ComboStateUseCase(coboStateRepository);
    }   

    @Bean 
    public ComboProfissionsUseCase comboProfissionsUseCase(ComboRepository
     coboStateRepository){
        return new ComboProfissionsUseCase(coboStateRepository);
    }   


    @Bean 
    public InstallmentPdfUseCase installmentPdfUseCase(UserRepository userRepository){

        return new InstallmentPdfUseCase(userRepository);
    }

    @Bean 
    public FindCepUseCase findCepUseCase(RestClient restClient){

        return new FindCepUseCase(restClient);
    }

    @Bean 
    public GetUsersUseCase getUsersUseCase(UserRepository userRepository){

        return new GetUsersUseCase(userRepository);
    }

    @Bean 
    public FindPermissionsUseCase findPermissionsUseCase(PermissionRepository permissionRepository, RolesRepository rolesRepository){

        return new FindPermissionsUseCase(permissionRepository,rolesRepository);
    }

    @Bean 
    public UpdatePermissionsRoleUseCase updatePermissionsRoleUseCase(RolesRepository rolesRepository, PermissionRepository permissionRepository, PermissionRoleRepository permissionRoleRepository){

        return new UpdatePermissionsRoleUseCase(rolesRepository,permissionRepository, permissionRoleRepository);
    }
    
    @Bean 
    public RefreshUseCase refreshUseCase(UserRefreshTokenRepository userRefreshTokenRepository, JwtAuthorization jwtAuthorization){

        return new RefreshUseCase(userRefreshTokenRepository, jwtAuthorization);
    }   

    @Bean 
    public UserLimitsUseCase userLimitsUseCase(UserScoreRepository userScoreRepository, ContractRepository contractRepository, ContractBilletsRepository contractBilletsRepository, BankBilletsRepository bankBilletsRepository, UserProfessionRepository userProfessionRepository, UserRepository userRepository){

        return new UserLimitsUseCase(userScoreRepository, bankBilletsRepository, contractBilletsRepository, contractRepository, userProfessionRepository, userRepository);
    }
}
