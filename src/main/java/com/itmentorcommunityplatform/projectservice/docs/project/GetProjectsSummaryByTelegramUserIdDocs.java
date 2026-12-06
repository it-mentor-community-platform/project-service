package com.itmentorcommunityplatform.projectservice.docs.project;

import com.itmentorcommunityplatform.projectservice.dto.ErrorResponse;
import com.itmentorcommunityplatform.projectservice.dto.response.ProjectsSummaryResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(
        summary = "Get user's projects summary by Telegram user ID",
        description = """
                Returns a summary of the specified user's projects grouped by roadmap project.
                
                Each key is a roadmap project (e.g. HANGMAN, SIMULATION, CURRENCY_EXCHANGE,
                TENNIS_SCOREBOARD, WEATHER_VIEWER, CLOUD_FILE_STORAGE, TASK_TRACKER, OTHER),
                each value is a list of unique programming languages used in implementations
                of that roadmap type for the specified user.
                
                Languages are returned in their original stored form and ordered by the
                timestamp of the first implementation submission using that language
                (added_timestamp ascending).
                
                Roadmap project types without implementations are excluded.
                If the user has no implementations, an empty object is returned.
                
                The OTHER project type is returned alongside other project types.
                """,
        parameters = {
                @Parameter(
                        name = "telegram_user_id",
                        in = ParameterIn.PATH,
                        required = true,
                        description = "Telegram user ID",
                        example = "123456789"
                )
        }
)
@ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "User's projects summary successfully returned",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ProjectsSummaryResponse.class),
                        examples = {
                                @ExampleObject(
                                        name = "Non-empty summary",
                                        value = """
                                                {
                                                  "CURRENCY_EXCHANGE": ["Java", "C#"],
                                                  "HANGMAN": ["Rust"],
                                                  "SIMULATION": ["Java"]
                                                }
                                                """
                                ),
                                @ExampleObject(
                                        name = "Empty summary",
                                        value = "{}"
                                )
                        }
                )
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid Telegram user ID",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class),
                        examples = @ExampleObject(
                                value = """
                                        {
                                          "message": "Invalid Telegram user ID"
                                        }
                                        """
                        )
                )
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Unexpected internal server error",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorResponse.class),
                        examples = @ExampleObject(
                                value = """
                                        {
                                          "message": "Unknown error"
                                        }
                                        """
                        )
                )
        )
})
public @interface GetProjectsSummaryByTelegramUserIdDocs {
}
